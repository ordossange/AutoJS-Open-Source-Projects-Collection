package com.autoxpor.security;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Authenticated principal attached to the Spring Security context.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserPrincipal {

    private Long id;
    private String email;
    private List<String> roles;

    public boolean hasRole(String role) {
        return roles != null && roles.contains(role);
    }
}
