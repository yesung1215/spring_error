package com.app.error.service;

import com.app.error.exception.MemberJoinException;
import com.app.error.exception.MemberLoginException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MemberServiceImpl implements MemberService {
    @Override
    public void join() {
        String memberEmail = "test123@gmail.com";
        if(memberEmail.equals("test123@gmail.com")){
            throw new MemberJoinException("회원가입이 실패했습니다.");
        }
    }

    @Override
    public void login() {
        String memberEmail = "test123@gmail.com";
        if(memberEmail.equals("test123@gmail.com")){
            throw new MemberLoginException("로그인이 실패했습니다.");
        }

    }

    @Override
    public void modify() {

    }

    @Override
    public void withdraw() {

    }
}
