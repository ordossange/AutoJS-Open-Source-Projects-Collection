package com.autoxpor.modules.auth.controller;

import com.autoxpor.common.Result;
import com.autoxpor.modules.auth.dto.LoginRequest;
import com.autoxpor.modules.auth.dto.RefreshRequest;
import com.autoxpor.modules.auth.dto.RegisterRequest;
import com.autoxpor.modules.auth.service.AuthService;
import com.autoxpor.modules.auth.vo.AuthResponse;
import com.autoxpor.modules.auth.vo.UserVO;
import com.autoxpor.modules.user.service.UserService;
import com.autoxpor.security.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Authentication endpoints. register/login/refresh are public.
 */
@Tag(name = "Auth", description = "Register / login / refresh / me")
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @Operation(summary = "Register (always grants customer role)")
    @PostMapping("/register")
    public Result<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return Result.ok(authService.register(request));
    }

    @Operation(summary = "Login with email + password")
    @PostMapping("/login")
    public Result<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return Result.ok(authService.login(request));
    }

    @Operation(summary = "Exchange refresh token for a fresh token pair")
    @PostMapping("/refresh")
    public Result<AuthResponse> refresh(@Valid @RequestBody RefreshRequest request) {
        return Result.ok(authService.refresh(request.getRefreshToken()));
    }

    @Operation(summary = "Current user profile and roles")
    @GetMapping("/me")
    public Result<UserVO> me() {
        Long uid = SecurityUtils.requireUserId();
        return Result.ok(userService.toVO(userService.getActiveById(uid)));
    }
}
