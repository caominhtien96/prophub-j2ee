package com.prophub.enums;

public enum ListingType {
    SALE("Mua bán"),
    RENT("Cho thuê");

    private final String displayName;

    ListingType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
