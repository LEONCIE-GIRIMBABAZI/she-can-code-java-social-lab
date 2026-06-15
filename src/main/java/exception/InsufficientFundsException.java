package com.company.lab1.exception;

public class InsufficientFundsException extends TransactionException {
    private final String errorCode;

    public InsufficientFundsException(String errorCode, String message) {
        super(errorCode, message);
        this.errorCode = errorCode;
    }

    public InsufficientFundsException(String errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
        this.errorCode = errorCode;
    }

    @Override
    public String getErrorCode() {
        return errorCode;
    }
}