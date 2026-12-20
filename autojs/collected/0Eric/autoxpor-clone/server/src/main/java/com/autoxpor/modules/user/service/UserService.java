package com.autoxpor.modules.user.service;

import com.autoxpor.modules.auth.vo.UserVO;
import com.autoxpor.modules.user.dto.ProfileUpdateRequest;
import com.autoxpor.modules.user.dto.SupplierProfileRequest;
import com.autoxpor.modules.user.entity.SupplierProfile;
import com.autoxpor.modules.user.entity.User;

/**
 * User profile operations shared across modules.
 */
public interface UserService {

    User getByEmail(String email);

    User getActiveById(Long id);

    UserVO toVO(User user);

    User updateProfile(Long userId, ProfileUpdateRequest request);

    SupplierProfile getSupplierProfile(Long userId);

    SupplierProfile upsertSupplierProfile(Long userId, SupplierProfileRequest request);

    String rolesToJson(java.util.List<String> roles);

    java.util.List<String> rolesOf(User user);
}
