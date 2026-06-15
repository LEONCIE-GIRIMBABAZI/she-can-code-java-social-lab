package com.company.lab1.exception;

public class FraudDetectedException extends TransactionException {
    private final String errorCode;

    public FraudDetectedException(String errorCode, String message) {
        super(errorCode, message);
        this.errorCode = errorCode;
    }

    public FraudDetectedException(String errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
        this.errorCode = errorCode;
    }

    @Override
    public String getErrorCode() {
        return errorCode;
    }
}