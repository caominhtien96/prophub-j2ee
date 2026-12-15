package com.prophub.enums;

public enum Role {
    USER("Người dùng"),
    AGENT("Môi giới"),
    ADMIN("Quản trị viên");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
