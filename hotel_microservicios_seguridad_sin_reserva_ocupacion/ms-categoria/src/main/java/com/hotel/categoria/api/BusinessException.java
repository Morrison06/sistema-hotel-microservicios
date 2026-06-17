package com.hotel.categoria.api;

public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
