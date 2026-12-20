package com.autoxpor.modules.user.controller;

import com.autoxpor.common.BizException;
import com.autoxpor.common.Result;
import com.autoxpor.modules.auth.vo.UserVO;
import com.autoxpor.modules.user.dto.ProfileUpdateRequest;
import com.autoxpor.modules.user.dto.SupplierProfileRequest;
import com.autoxpor.modules.user.entity.SupplierProfile;
import com.autoxpor.modules.user.service.UserService;
import com.autoxpor.security.RequireRole;
import com.autoxpor.security.Roles;
import com.autoxpor.security.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Self-service user profile endpoints.
 */
@Tag(name = "User", description = "My profile + supplier profile")
@RestController
@RequestMapping("/api/v1/users/me")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "Update my personal profile")
    @PutMapping
    @RequireRole
    public Result<UserVO> updateProfile(@Valid @RequestBody ProfileUpdateRequest request) {
        Long uid = SecurityUtils.requireUserId();
        return Result.ok(userService.toVO(userService.updateProfile(uid, request)));
    }

    @Operation(summary = "My supplier profile (suppliers)")
    @GetMapping("/supplier-profile")
    @RequireRole({Roles.SUPPLIER})
    public Result<Map<String, Object>> supplierProfile() {
        Long uid = SecurityUtils.requireUserId();
        SupplierProfile profile = userService.getSupplierProfile(uid);
        if (profile == null) {
            throw BizException.notFound("Supplier profile not found");
        }
        return Result.ok(Map.of(
                "id", profile.getId(),
                "companyName", profile.getCompanyName(),
                "country", profile.getCountry(),
                "phoneNumbers", com.autoxpor.common.util.JsonUtils.toStringList(profile.getPhoneNumbers()),
                "status", profile.getStatus()
        ));
    }

    @Operation(summary = "Create/update my supplier profile (suppliers)")
    @PutMapping("/supplier-profile")
    @RequireRole({Roles.SUPPLIER})
    public Result<Map<String, Object>> upsertSupplierProfile(@Valid @RequestBody SupplierProfileRequest request) {
        Long uid = SecurityUtils.requireUserId();
        SupplierProfile profile = userService.upsertSupplierProfile(uid, request);
        return Result.ok(Map.of(
                "id", profile.getId(),
                "companyName", profile.getCompanyName(),
                "country", profile.getCountry(),
                "phoneNumbers", com.autoxpor.common.util.JsonUtils.toStringList(profile.getPhoneNumbers()),
                "status", profile.getStatus()
        ));
    }
}
