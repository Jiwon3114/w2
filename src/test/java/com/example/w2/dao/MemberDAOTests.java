package com.example.w2.dao;

import com.example.w2.domain.MemberVO;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@Log4j2
public class MemberDAOTests {

    private MemberDAO memberDAO;

    @BeforeEach
    public void ready() {
        memberDAO = new MemberDAO();
    }

    @Test
    public void testGetWithPW() throws Exception {

        String mid = "hkd";
        String mpw = "hkd1234";

        MemberVO vo = memberDAO.getWithPassword(mid, mpw);

        log.info("멤버vo--->"+vo);

    }

}
