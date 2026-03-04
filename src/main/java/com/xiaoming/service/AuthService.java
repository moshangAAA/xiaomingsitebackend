package com.xiaoming.service;

import com.xiaoming.dto.LoginRequest;
import com.xiaoming.dto.SignupRequest;
import com.xiaoming.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse signup(SignupRequest request);
    AuthResponse login(LoginRequest request);
}
