package com.session02_bai5.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class WishRecord {
    private final String wishType;
    private final String status;       // SUCCESS hoặc REJECTED
    private final String message;
    private final LocalDateTime timestamp;

    public WishRecord(String wishType, String status, String message) {
        this.wishType = wishType;
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }
}