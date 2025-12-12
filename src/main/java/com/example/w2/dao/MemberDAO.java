package com.example.w2.dao;

import com.example.w2.domain.MemberVO;
import lombok.Cleanup;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MemberDAO
{
    public MemberVO getWithPassword(String mid, String mpw)
                                    throws Exception {
        String query = "select mid, mpw, mname from tbl_member where mid=? and mpw=? ";

        MemberVO memberVO = null;

        @Cleanup Connection conn = ConnectionUtil.INSTANCE.getConnection();
        @Cleanup PreparedStatement pstmt = conn.prepareStatement(query);
        pstmt.setString(1, mid);
        pstmt.setString(2, mpw);

        @Cleanup ResultSet resultSet = pstmt.executeQuery();

        resultSet.next();

        memberVO = MemberVO.builder()
        .mid(resultSet.getString(1))
        .mpw(resultSet.getString(2))
        .mname(resultSet.getString(3))
                .build();

        return memberVO;
    }
}
