package com.springboot.member;

import com.springboot.member.dto.MemberDto;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/v1/members")
public class MemberController {

    @PostMapping
    public String postMember(@RequestParam("email") String email,
                             @RequestParam("name") String name,
                             @RequestParam("phone") String phone,
                             Model model) {
        System.out.println("# email: " + email);
        System.out.println("# name: " + name);
        System.out.println("# phone: " + phone);

        model.addAttribute("email", email);
        model.addAttribute("name", name);
        model.addAttribute("phone", phone);

        return "memberResult";
    }

    @GetMapping("/{member-id}")
    public String getMember(@PathVariable("member-id") long memberId, Model model) {
        if (memberId < 1) {
            throw new IllegalArgumentException("회원 ID는 1 이상이어야 합니다: " + memberId);
        }
        System.out.println("# memberId: " + memberId);
        model.addAttribute("memberId", memberId);
        return "memberDetail";
    }

    @GetMapping
    public String getMembers() {
        System.out.println("# get Members");
        return "memberList";
    }

    @GetMapping("/header")
    public String getUserAgent(@RequestHeader("User-Agent") String userAgent, Model model) {
        System.out.println("# User-Agent: " + userAgent);
        model.addAttribute("userAgent", userAgent);
        return "memberHeader";
    }

    @GetMapping("/set-cookie")
    public String setCookie(HttpServletResponse response) {
        Cookie cookie = new Cookie("userToken", "abc123xyz");
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setMaxAge(60 * 60);
        response.addCookie(cookie);
        return "cookieSet";
    }

    @GetMapping("/cookie")
    public String getCookieToken(@CookieValue("userToken") String token, Model model) {
        System.out.println("# userToken: " + token);
        model.addAttribute("token", token);
        return "memberCookie";
    }

    @PostMapping(value = "/json", consumes = "application/json")
    public String postMemberJson(@RequestBody MemberDto memberDto, Model model) {
        System.out.println("# email: " + memberDto.getEmail());
        model.addAttribute("email", memberDto.getEmail());
        model.addAttribute("name", memberDto.getName());
        model.addAttribute("phone", memberDto.getPhone());
        return "memberResult";
    }

    @GetMapping("/form")
    public String getMemberForm() {
        return "memberForm";
    }

    @PostMapping("/form")
    public String postMemberForm(@ModelAttribute MemberDto memberDto, Model model) {
        System.out.println("# email: " + memberDto.getEmail());
        model.addAttribute("email", memberDto.getEmail());
        model.addAttribute("name", memberDto.getName());
        model.addAttribute("phone", memberDto.getPhone());
        return "memberResult";
    }

    // GET /v1/members/{member-id}/json: 같은 회원 정보를 JSON으로 응답합니다.
    @GetMapping("/{member-id}/json")
    @ResponseBody
    public MemberDto getMemberJson(@PathVariable("member-id") long memberId) {
        MemberDto dto = new MemberDto();
        dto.setEmail("hgd@gmail.com");
        dto.setName("홍길동");
        dto.setPhone("010-1234-5678");
        return dto;
    }
}
