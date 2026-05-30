package com.coworking.model;

public enum BookingStatus {
    ACTIVE("ACTIVE"),
    CANCELLED("CANCELLED");

    private final String code;

    BookingStatus(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static BookingStatus fromCode(String code) {
        for (BookingStatus status : BookingStatus.values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown status: " + code);
    }
}