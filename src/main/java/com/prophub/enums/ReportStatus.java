package com.prophub.enums;

public enum ReportStatus {
    OPEN("Đang mở"),
    RESOLVED("Đã xử lý");

    private final String displayName;

    ReportStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
