package com.hotel.hotel.api;

public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
