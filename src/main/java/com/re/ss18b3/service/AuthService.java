package com.re.ss18b3.service;


import com.re.ss18b3.dto.ApiResponse;
import com.re.ss18b3.dto.AuthResponse;
import com.re.ss18b3.dto.LoginRequest;
import com.re.ss18b3.dto.RegisterRequest;

public interface AuthService {

    ApiResponse<String> register(RegisterRequest request);

    ApiResponse<AuthResponse> login(LoginRequest request);
}
