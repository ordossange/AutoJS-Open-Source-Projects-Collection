package com.autoxpor.modules.auth.service;

import com.autoxpor.modules.auth.dto.LoginRequest;
import com.autoxpor.modules.auth.dto.RegisterRequest;
import com.autoxpor.modules.auth.vo.AuthResponse;

/**
 * Authentication flows: register / login / refresh.
 */
public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refresh(String refreshToken);
}
