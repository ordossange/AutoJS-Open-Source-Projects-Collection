package com.autoxpor.modules.auth.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Public-safe representation of a user.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserVO {

    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String country;
    private String phone;
    private String avatarUrl;
    private String status;
    private List<String> roles;
}
