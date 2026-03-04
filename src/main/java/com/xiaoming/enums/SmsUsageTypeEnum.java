package com.xiaoming.enums;

import com.xiaoming.exception.InvalidCodeException;

public enum SmsUsageTypeEnum {
    SIGNUP("SIGNUP", "User Signup"),
    LOGIN("LOGIN", "User Login"),
    RESET_PASSWORD("RESET_PASSWORD", "Password Reset");

    private final String code;
    private final String description;

    SmsUsageTypeEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    // Helper: Get enum from code
    public static SmsUsageTypeEnum fromCode(String code) {
        for (SmsUsageTypeEnum type : SmsUsageTypeEnum.values()) {
            if (type.code.equals(code)) return type;
        }
        throw new InvalidCodeException("invalid code " + code);
    }
}
