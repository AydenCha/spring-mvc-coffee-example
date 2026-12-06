package com.springboot.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleIllegalArgument(IllegalArgumentException e,
                                        HttpServletRequest request,
                                        Model model) {
        model.addAttribute("status", 400);
        model.addAttribute("error", "잘못된 요청입니다.");
        model.addAttribute("message", e.getMessage());
        model.addAttribute("path", request.getRequestURI());
        return "error/custom-error";
    }
}
