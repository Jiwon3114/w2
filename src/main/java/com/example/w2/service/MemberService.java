package com.example.w2.service;

import com.example.w2.domain.MemberVO;
import com.example.w2.dto.MemberDTO;
import lombok.extern.log4j.Log4j2;

import com.example.w2.dao.MemberDAO;
import com.example.w2.util.MapperUtil;

import org.modelmapper.ModelMapper;

@Log4j2
public enum MemberService
{

    INSTANCE;

    private MemberDAO dao;
    private ModelMapper modelMapper;

    MemberService()
    {
        dao = new MemberDAO();
        modelMapper = MapperUtil.INSTANCE.get();

    }
    public MemberDTO login(String mid, String mpw)
                        throws Exception {

        MemberVO vo = dao.getWithPassword(mid, mpw);

        MemberDTO DTO = modelMapper.map(vo, MemberDTO.class);

        return DTO;

    }

}




