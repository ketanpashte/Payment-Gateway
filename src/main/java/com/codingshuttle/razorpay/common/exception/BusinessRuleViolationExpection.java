package com.codingshuttle.razorpay.common.exception;


import lombok.Getter;

@Getter
public class BusinessRuleViolationExpection extends RuntimeException {

    private final String errorCode;

    public BusinessRuleViolationExpection(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
}
