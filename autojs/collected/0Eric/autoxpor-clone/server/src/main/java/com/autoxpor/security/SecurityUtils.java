package com.autoxpor.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * Small utility to read the current authenticated principal.
 */
public final class SecurityUtils {

    private SecurityUtils() {
    }

    public static UserPrincipal currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof UserPrincipal up) {
            return up;
        }
        return null;
    }

    public static Long currentUserId() {
        UserPrincipal up = currentUser();
        return up == null ? null : up.getId();
    }

    public static String currentEmail() {
        UserPrincipal up = currentUser();
        return up == null ? null : up.getEmail();
    }

    public static boolean isAuthenticated() {
        return currentUser() != null;
    }

    /** Throws 401 if no current user. */
    public static Long requireUserId() {
        UserPrincipal up = currentUser();
        if (up == null) {
            throw com.autoxpor.common.BizException.unauthorized("Please sign in");
        }
        return up.getId();
    }
}
