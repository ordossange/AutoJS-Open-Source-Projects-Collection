package com.autoxpor.security;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Method-level RBAC guard. Place on controller methods.
 * <ul>
 *   <li>{@code @RequireRole} with no values = any authenticated user.</li>
 *   <li>{@code @RequireRole("supplier")} = any of the listed roles allowed.</li>
 * </ul>
 * Enforcement happens in {@link RoleInterceptor}.
 */
@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RequireRole {

    /** Roles allowed to invoke the endpoint. Empty = authenticated only. */
    String[] value() default {};
}
