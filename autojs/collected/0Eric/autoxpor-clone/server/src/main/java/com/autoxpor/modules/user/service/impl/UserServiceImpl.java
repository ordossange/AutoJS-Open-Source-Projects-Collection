package com.autoxpor.modules.user.service.impl;

import com.autoxpor.common.BizException;
import com.autoxpor.common.util.JsonUtils;
import com.autoxpor.modules.auth.vo.UserVO;
import com.autoxpor.modules.user.dto.ProfileUpdateRequest;
import com.autoxpor.modules.user.dto.SupplierProfileRequest;
import com.autoxpor.modules.user.entity.SupplierProfile;
import com.autoxpor.modules.user.entity.User;
import com.autoxpor.modules.user.mapper.SupplierProfileMapper;
import com.autoxpor.modules.user.mapper.UserMapper;
import com.autoxpor.modules.user.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * User profile service implementation.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    public static final String STATUS_ACTIVE = "active";

    private final UserMapper userMapper;
    private final SupplierProfileMapper supplierProfileMapper;

    @Override
    public User getByEmail(String email) {
        if (!StringUtils.hasText(email)) {
            return null;
        }
        LambdaQueryWrapper<User> qw = Wrappers.lambdaQuery(User.class)
                .eq(User::getEmail, email.trim().toLowerCase());
        return userMapper.selectOne(qw);
    }

    @Override
    public User getActiveById(Long id) {
        User user = userMapper.selectById(id);
        if (user == null || Boolean.TRUE.equals(user.getDeleted())
                || !STATUS_ACTIVE.equals(user.getStatus())) {
            return null;
        }
        return user;
    }

    @Override
    public UserVO toVO(User user) {
        if (user == null) {
            return null;
        }
        return new UserVO(
                user.getId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getCountry(),
                user.getPhone(),
                user.getAvatarUrl(),
                user.getStatus(),
                rolesOf(user)
        );
    }

    @Override
    @Transactional
    public User updateProfile(Long userId, ProfileUpdateRequest request) {
        User user = getActiveById(userId);
        if (user == null) {
            throw BizException.notFound("User not found");
        }
        if (StringUtils.hasText(request.getFirstName())) {
            user.setFirstName(request.getFirstName().trim());
        }
        if (StringUtils.hasText(request.getLastName())) {
            user.setLastName(request.getLastName().trim());
        }
        if (request.getCountry() != null) {
            user.setCountry(request.getCountry().trim());
        }
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone().trim());
        }
        if (request.getAvatarUrl() != null) {
            user.setAvatarUrl(request.getAvatarUrl().trim());
        }
        if (StringUtils.hasText(request.getEmail())) {
            String newEmail = request.getEmail().trim().toLowerCase();
            if (!newEmail.equals(user.getEmail())) {
                User existing = getByEmail(newEmail);
                if (existing != null && !existing.getId().equals(userId)) {
                    throw BizException.conflict("Email already in use");
                }
                user.setEmail(newEmail);
            }
        }
        userMapper.updateById(user);
        return getActiveById(userId);
    }

    @Override
    public SupplierProfile getSupplierProfile(Long userId) {
        if (userId == null) {
            return null;
        }
        return supplierProfileMapper.selectOne(Wrappers.lambdaQuery(SupplierProfile.class)
                .eq(SupplierProfile::getUserId, userId));
    }

    @Override
    @Transactional
    public SupplierProfile upsertSupplierProfile(Long userId, SupplierProfileRequest request) {
        SupplierProfile profile = getSupplierProfile(userId);
        if (profile == null) {
            profile = new SupplierProfile();
            profile.setUserId(userId);
            profile.setCountry(request.getCountry());
            profile.setStatus(STATUS_ACTIVE);
            profile.setCompanyName(request.getCompanyName());
            profile.setPhoneNumbers(JsonUtils.toJson(request.getPhoneNumbers()));
            supplierProfileMapper.insert(profile);
        } else {
            profile.setCompanyName(request.getCompanyName());
            if (request.getCountry() != null) {
                profile.setCountry(request.getCountry());
            }
            profile.setPhoneNumbers(JsonUtils.toJson(request.getPhoneNumbers()));
            supplierProfileMapper.updateById(profile);
        }
        return profile;
    }

    @Override
    public String rolesToJson(List<String> roles) {
        return JsonUtils.toJson(roles);
    }

    @Override
    public List<String> rolesOf(User user) {
        return user == null ? List.of() : user.roleList();
    }
}
