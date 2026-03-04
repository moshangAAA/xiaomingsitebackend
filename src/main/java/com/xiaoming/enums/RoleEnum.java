package com.xiaoming.enums;

import com.xiaoming.exception.InvalidCodeException;
import lombok.Getter;

/**
 * User role enumeration (for permission control)
 * - SUPER_ADMIN: Full access (manage all resource)
 * - ADMIN: Manage products/news, view users
 * - OPERATOR: Only manage prducts/news (no user access)
 * - USER: Regular user (no admin access)
 */
@Getter
public enum RoleEnum {
    SUPER_ADMIN("SUPER_ADMIN", "Super Administrator"),
    ADMIN("ADMIN", "Administrator"),
    OPERATOR("OPERATOR", "Operator"),
    USER("USER", "Regular User");

    private final String code;
    private final String description;

    RoleEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    // Helper method to get enum from code
    public static RoleEnum fromCode(String code) {
        for (RoleEnum role : RoleEnum.values()) {
            if (role.getCode().equals(code)) return role;
        }
        throw new InvalidCodeException("invalid role code");
    }

}
