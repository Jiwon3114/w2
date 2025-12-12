package com.example.w2.service;

import com.example.w2.dto.MemberDTO;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@Log4j2
public class MemberServiceTests {
    private MemberService memberService;

    @BeforeEach
    public void ready()
    {
        memberService = MemberService.INSTANCE;
    }

    @Test
    public void testLogin() throws Exception
    {
    String mid ="hkd";
    String mpw = "hkd1234";

    MemberDTO memberDTO = memberService.login(mid, mpw);
    log.info("멤버 서비스 테스트--->" + memberDTO);
    }
}
