package com.xiaoming.enums;

import com.xiaoming.exception.InvalidCodeException;
import lombok.Getter;

/**
 * Common status enumeration (reusable for Our Product/News and User)
 */
@Getter
public enum StatusEnum {
    ENABLED("ENABLED", "Enabled"),
    DISABLED("DISABLED", "Disabled"),
    DRAFT("DRAFT", "Draft"),       // For News/Product
    PUBLISHED("PUBLISHED", "Published"), // For News/Product
    DELETED("DELETED", "Soft Deleted");

    private final String code;
    private final String description;

    StatusEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public static StatusEnum fromCode(String code) {
        for (StatusEnum status : StatusEnum.values()) {
            if (status.getCode().equals(code)) return status;
        }
        throw new InvalidCodeException("Invalid Status Code: " + code);
    }
}
