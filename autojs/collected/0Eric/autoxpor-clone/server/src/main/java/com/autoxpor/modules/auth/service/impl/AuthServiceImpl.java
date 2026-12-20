package com.autoxpor.modules.auth.service.impl;

import com.autoxpor.common.BizException;
import com.autoxpor.common.util.JsonUtils;
import com.autoxpor.modules.auth.dto.LoginRequest;
import com.autoxpor.modules.auth.dto.RegisterRequest;
import com.autoxpor.modules.auth.service.AuthService;
import com.autoxpor.modules.auth.vo.AuthResponse;
import com.autoxpor.modules.user.entity.User;
import com.autoxpor.modules.user.mapper.UserMapper;
import com.autoxpor.modules.user.service.UserService;
import com.autoxpor.modules.user.service.impl.UserServiceImpl;
import com.autoxpor.security.JwtService;
import com.autoxpor.security.Roles;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Auth service implementation. BCrypt passwords, JWT access(2h)+refresh(7d).
 * Registration always grants the customer role (M1).
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Value("${autoxpor.jwt.access-ttl-minutes:120}")
    private long accessTtlMinutes;

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = request.getEmail().trim().toLowerCase();
        if (userService.getByEmail(email) != null) {
            throw BizException.conflict("Email already registered");
        }
        User user = new User();
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName().trim());
        user.setLastName(request.getLastName() == null ? "" : request.getLastName().trim());
        user.setCountry(request.getCountry());
        user.setPhone(request.getPhone());
        user.setRoles(JsonUtils.toJson(List.of(Roles.CUSTOMER)));
        user.setStatus(UserServiceImpl.STATUS_ACTIVE);
        userMapper.insert(user);
        return issueTokens(user);
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        String email = request.getEmail().trim().toLowerCase();
        User user = userService.getByEmail(email);
        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw BizException.unauthorized("Invalid email or password");
        }
        if (!UserServiceImpl.STATUS_ACTIVE.equals(user.getStatus()) || Boolean.TRUE.equals(user.getDeleted())) {
            throw BizException.forbidden("Account is disabled");
        }
        return issueTokens(user);
    }

    @Override
    public AuthResponse refresh(String refreshToken) {
        if (refreshToken == null || refreshToken.isBlank()) {
            throw BizException.unauthorized("Missing refresh token");
        }
        final Claims claims;
        try {
            claims = jwtService.parse(refreshToken);
        } catch (Exception ex) {
            throw BizException.unauthorized("Invalid or expired refresh token");
        }
        if (!JwtService.TYPE_REFRESH.equals(claims.get(JwtService.CLAIM_TYPE, String.class))
                || jwtService.isExpired(claims)) {
            throw BizException.unauthorized("Invalid or expired refresh token");
        }
        Long uid = claims.get(JwtService.CLAIM_UID, Long.class);
        User user = userService.getActiveById(uid);
        if (user == null) {
            throw BizException.unauthorized("Account no longer active");
        }
        return issueTokens(user);
    }

    private AuthResponse issueTokens(User user) {
        List<String> roles = userService.rolesOf(user);
        String access = jwtService.createAccessToken(user.getId(), user.getEmail(), roles);
        String refresh = jwtService.createRefreshToken(user.getId(), user.getEmail());
        return new AuthResponse(access, refresh, accessTtlMinutes * 60L, userService.toVO(user));
    }
}
