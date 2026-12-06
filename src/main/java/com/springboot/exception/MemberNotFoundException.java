package com.springboot.exception;

// 회원을 찾지 못했을 때 던지는 예외
public class MemberNotFoundException extends RuntimeException {
    public MemberNotFoundException(String message) {
        super(message);
    }
}
