package com.educenter.educenterback.shared;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class AuthenticationHolder {

    public static String getCurrentUser(boolean isId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String[] parts = authentication.getName().split(",");

        if (isId && parts.length > 0)
            return parts[0].trim();

        return parts[1].trim();
    }
}
