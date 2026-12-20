package com.autoxpor.modules.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Refresh payload: the refresh token issued at login.
 */
@Data
public class RefreshRequest {

    @NotBlank(message = "refreshToken is required")
    private String refreshToken;
}
