package com.fixnow.FixNow.common.exception;

public class DuplicateServiceException extends RuntimeException {

    public DuplicateServiceException(String message) {
        super(message);
    }
}