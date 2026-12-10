package com.springboot.client;

import java.util.Map;

import com.springboot.member.dto.MemberResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Controller
@ResponseBody
@RequestMapping("/api/v1/client")
public class MemberClientController {

    private final RestClient restClient = RestClient.create("http://localhost:8080");

    @GetMapping("/members/{member-id}/text")
    public String getMemberText(@PathVariable("member-id") long memberId) {
        String body = restClient.get()
                .uri("/api/v1/members/{id}", memberId)
                .retrieve()
                .body(String.class);
        System.out.println("# body: " + body);
        return body;
    }

    @GetMapping("/members/{member-id}")
    public MemberResponse getMember(@PathVariable("member-id") long memberId) {
        return restClient.get()
                .uri("/api/v1/members/{id}", memberId)
                .retrieve()
                .body(MemberResponse.class);
    }

    @GetMapping("/members/{member-id}/entity")
    public Map<String, Object> getMemberEntity(@PathVariable("member-id") long memberId) {
        try {
            ResponseEntity<MemberResponse> response = restClient.get()
                    .uri("/api/v1/members/{id}", memberId)
                    .retrieve()
                    .toEntity(MemberResponse.class);
            return Map.of("status", response.getStatusCode().value(),
                    "memberIdHeader", response.getHeaders().getFirst("X-Member-Id"),
                    "name", response.getBody().getName());
        } catch (HttpClientErrorException e) {
            return Map.of("status", e.getStatusCode().value(), "error", e.getResponseBodyAsString());
        }
    }
}
