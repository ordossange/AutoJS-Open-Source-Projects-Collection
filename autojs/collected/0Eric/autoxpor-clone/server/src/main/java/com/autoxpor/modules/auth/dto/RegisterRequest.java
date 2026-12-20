package com.autoxpor.modules.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * Public registration payload. New accounts always start with the customer role.
 */
@Data
public class RegisterRequest {

    @NotBlank(message = "email is required")
    @Email(message = "invalid email")
    @Size(max = 255, message = "email too long")
    private String email;

    @NotBlank(message = "password is required")
    @Size(min = 6, max = 72, message = "password must be 6-72 characters")
    private String password;

    @NotBlank(message = "firstName is required")
    @Size(max = 100)
    private String firstName;

    @Size(max = 100)
    private String lastName;

    @Size(max = 100)
    private String country;

    @Size(max = 50)
    private String phone;
}
