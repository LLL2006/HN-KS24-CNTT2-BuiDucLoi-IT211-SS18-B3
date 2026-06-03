package com.re.ss18b3.service.impl;


import com.re.ss18b3.dto.*;
import com.re.ss18b3.entity.User;
import com.re.ss18b3.repository.UserRepository;
import com.re.ss18b3.security.JwtTokenProvider;
import com.re.ss18b3.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public ApiResponse<String> register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return new ApiResponse<>(
                    false,
                    "Email đã tồn tại",
                    null,
                    HttpStatus.BAD_REQUEST
            );
        }

        String role = request.getRole();

        if (role == null || role.isBlank()) {
            role = "ROLE_USER";
        }

        User user = User.builder()
                .phone(request.getPhone())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build();

        userRepository.save(user);

        return new ApiResponse<>(
                true,
                "Đăng ký tài khoản thành công",
                "Email: " + user.getEmail(),
                HttpStatus.CREATED
        );
    }

    @Override
    public ApiResponse<AuthResponse> login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Sai email hoặc mật khẩu"));

        UserDetails userDetails =
                org.springframework.security.core.userdetails.User
                        .withUsername(user.getEmail())
                        .password(user.getPassword())
                        .authorities(user.getRole())
                        .build();

        String accessToken = jwtTokenProvider.generateAccessToken(userDetails);
        String refreshToken = jwtTokenProvider.generateRefreshToken(userDetails);

        AuthResponse authResponse =
                new AuthResponse(accessToken, refreshToken);

        return new ApiResponse<>(
                true,
                "Đăng nhập thành công",
                authResponse,
                HttpStatus.OK
        );
    }
}
