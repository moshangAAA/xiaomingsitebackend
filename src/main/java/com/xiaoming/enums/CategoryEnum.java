package com.xiaoming.enums;

import com.xiaoming.exception.InvalidCodeException;
import lombok.Getter;

@Getter
public enum CategoryEnum {
    INDUSTRY("INDUSTRY", "Industry News/Products"),
    COMPANY_ABOUT("COMPANY_ABOUT", "Company About Us"),
    PRODUCT("PRODUCT", "Product Information");

    private final String code;
    private final String description;

    CategoryEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    // Helper: Get enum from code (avoids manual lookup)
    public static CategoryEnum fromCode(String code) {
        for (CategoryEnum category : CategoryEnum.values()) {
            if (category.code.equals(code)) return category;
        }
        throw new InvalidCodeException("invalid code " + code);
    }
}
