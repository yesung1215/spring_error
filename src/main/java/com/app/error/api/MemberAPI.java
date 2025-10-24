package com.app.error.api;

import com.app.error.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/members/*")
@RequiredArgsConstructor
public class MemberAPI {

    private final MemberService memberService;

    @GetMapping("join")
    public void join() {
        memberService.join();
    }

    @GetMapping("login")
    public void login() {
        memberService.login();
    }

    @GetMapping("modify")
    public void modify() {
        memberService.modify();
    }

    @GetMapping("withdraw")
    public void withdraw() {
        memberService.withdraw();
    }
}
