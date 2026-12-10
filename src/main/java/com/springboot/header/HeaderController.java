package com.springboot.header;

import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
@RequestMapping("/api/v1/headers")
public class HeaderController {

    // (1) 헤더 하나: @RequestHeader("이름")
    @GetMapping("/one")
    public Map<String, String> getOne(@RequestHeader("User-Agent") String userAgent) {
        System.out.println("# User-Agent: " + userAgent);
        return Map.of("userAgent", userAgent);
    }

    // (2) 헤더 전체: @RequestHeader Map<String, String>
    @GetMapping("/all")
    public Map<String, String> getAll(@RequestHeader Map<String, String> headers) {
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            System.out.println("# " + entry.getKey() + ": " + entry.getValue());
        }
        return headers;
    }

    // (3) 서블릿 요청 객체: HttpServletRequest
    @GetMapping("/servlet")
    public Map<String, String> getByServlet(HttpServletRequest request) {
        String userAgent = request.getHeader("User-Agent");
        System.out.println("# User-Agent: " + userAgent);
        return Map.of("userAgent", userAgent);
    }

    // (4) HttpEntity: 헤더와 본문을 함께 담은 객체
    @GetMapping("/entity")
    public Map<String, Object> getByEntity(HttpEntity<String> httpEntity) {
        HttpHeaders headers = httpEntity.getHeaders();
        String host = headers.getFirst(HttpHeaders.HOST);   // 값 하나
        List<String> accept = headers.get(HttpHeaders.ACCEPT); // 값 목록
        System.out.println("# host: " + host + ", accept: " + accept);
        return Map.of("host", host, "accept", accept);
    }

    // (5) 응답 헤더: ResponseEntity + HttpHeaders
    @GetMapping("/response")
    public ResponseEntity<Map<String, String>> addHeader() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Geo-Location", "Korea,Seoul");
        return new ResponseEntity<>(Map.of("result", "ok"), headers, HttpStatus.OK);
    }

    // (6) 응답 헤더: HttpServletResponse
    @GetMapping("/servlet-response")
    public Map<String, String> addHeaderByServlet(HttpServletResponse response) {
        response.addHeader("X-Geo-Location", "Korea,Seoul");
        return Map.of("result", "ok");
    }
}
