package com.autoxpor.modules.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * Editable personal profile fields (partial update allowed).
 */
@Data
public class ProfileUpdateRequest {

    @Size(max = 100)
    private String firstName;

    @Size(max = 100)
    private String lastName;

    @Size(max = 100)
    private String country;

    @Size(max = 50)
    private String phone;

    @Size(max = 500)
    private String avatarUrl;

    @Email(message = "invalid email")
    @Size(max = 255)
    private String email;
}
