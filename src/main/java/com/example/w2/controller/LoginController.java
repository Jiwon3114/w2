package com.example.w2.controller;


import com.example.w2.dto.MemberDTO;
import com.example.w2.service.MemberService;
import lombok.extern.log4j.Log4j2;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
@Log4j2
public class LoginController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        log.info("Login get.................");

        request.getRequestDispatcher("/WEB-INF/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        log.info("login post..............");


        String mid = request.getParameter("mid");
        String mpw = request.getParameter("mpw");

        String auto =  request.getParameter("auto");
        boolean rememberMe = auto != null && auto.equals("on");

        log.info("------------------");
        log.info(rememberMe);

//        String string = mid+mpw;
//        HttpSession session = request.getSession();
//        session.setAttribute("loginInfo", string);

        try {
            MemberDTO memberDTO = MemberService.INSTANCE.login(mid, mpw);



            HttpSession session = request.getSession();
            session.setAttribute("loginInfo", memberDTO);
            response.sendRedirect("/todo/list");
        }
        catch (Exception e) {

            response.sendRedirect("/login?result=error");
        }
    }
}
