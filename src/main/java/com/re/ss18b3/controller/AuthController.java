package com.re.ss18b3.controller;

import com.re.ss18b3.dto.ApiResponse;
import com.re.ss18b3.dto.AuthResponse;
import com.re.ss18b3.dto.LoginRequest;
import com.re.ss18b3.dto.RegisterRequest;
import com.re.ss18b3.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        ApiResponse<String> response = authService.register(request);

        return new ResponseEntity<>(
                response,
                response.getHttpStatus()
        );
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginRequest request
    ) {
        ApiResponse<AuthResponse> response = authService.login(request);

        return new ResponseEntity<>(
                response,
                response.getHttpStatus()
        );
    }
}
