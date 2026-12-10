package com.springboot.member;

import java.util.HashMap;
import java.util.Map;

import com.springboot.exception.MemberNotFoundException;
import com.springboot.member.dto.MemberResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
@RequestMapping("/api/v1/members")
public class MemberApiController {

    // (1) POST /api/v1/members/map: Map을 반환하면 JSON으로 응답합니다.
    @PostMapping("/map")
    public Map<String, String> postMemberMap(@RequestParam("email") String email,
                                             @RequestParam("name") String name,
                                             @RequestParam("phone") String phone) {
        Map<String, String> response = new HashMap<>();
        response.put("email", email);
        response.put("name", name);
        response.put("phone", phone);
        return response;
    }

    // (2) POST /api/v1/members: ResponseEntity로 상태 코드 201을 함께 보냅니다.
    @PostMapping
    public ResponseEntity<Map<String, String>> postMember(@RequestParam("email") String email,
                                                          @RequestParam("name") String name,
                                                          @RequestParam("phone") String phone) {
        Map<String, String> response = new HashMap<>();
        response.put("email", email);
        response.put("name", name);
        response.put("phone", phone);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // (3) POST /api/v1/members/dto: 응답 DTO와 빌더 방식
    @PostMapping("/dto")
    public ResponseEntity<MemberResponse> postMemberDto(@RequestParam("email") String email,
                                                        @RequestParam("name") String name,
                                                        @RequestParam("phone") String phone) {
        MemberResponse response = new MemberResponse(email, name, phone);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // (4) GET /api/v1/members/{member-id}: 응답 헤더 추가
    @GetMapping("/{member-id}")
    public ResponseEntity<MemberResponse> getMember(@PathVariable("member-id") long memberId) {
        // 아직 데이터베이스가 없으므로 1번 회원만 있다고 가정합니다.
        if (memberId != 1) {
            throw new MemberNotFoundException("해당 ID의 회원을 찾을 수 없습니다: " + memberId);
        }

        MemberResponse response = new MemberResponse("hgd@gmail.com", "홍길동", "010-1234-5678");

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Member-Id", String.valueOf(memberId));

        return new ResponseEntity<>(response, headers, HttpStatus.OK);
    }
}
