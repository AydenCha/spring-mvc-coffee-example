package com.springboot.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

// 클라이언트에 보낼 오류 응답 형식
@Getter
@AllArgsConstructor
public class ErrorResponse {
    private String code;     // 예: MEMBER_NOT_FOUND
    private String message;  // 예: 해당 ID의 회원을 찾을 수 없습니다: 2
}
