package com.sakthi.jobwork.security;

import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {
    public static Long getCurrentOrganizationId() {
        Object principal = SecurityContextHolder.getContext().getAuthentication();
        if (principal instanceof UserPrincipal) {
            return ((UserPrincipal) principal).getOrganizationId();
        }
        return null;
    }
}
