package com.springboot.hello;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    // GET /hello 요청을 처리합니다.
    @GetMapping("/hello")
    @ResponseBody // 반환한 문자열을 View 이름으로 쓰지 않고 응답 본문에 그대로 씁니다.
    public String hello() {
        return "Hello, Spring Boot MVC!";
    }

    // GET /hello/json 요청을 처리합니다.
    @GetMapping("/hello/json")
    @ResponseBody // 반환한 Map은 HttpMessageConverter가 JSON으로 바꿉니다.
    public Map<String, String> helloJson() {
        return Map.of("message", "Hello, Spring Boot Web!");
    }
}
