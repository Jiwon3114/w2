package com.example.w2.controller;

import com.example.w2.dto.TodoDTO;
import com.example.w2.service.TodoService;
import lombok.extern.log4j.Log4j2;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "todoReadController", value = "/todo/read")
@Log4j2
public class TodoReadController extends HttpServlet {

    private TodoService todoService = TodoService.INSTANCE;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Long tno = Long.parseLong(request.getParameter("tno"));

            TodoDTO todoDTO = todoService.get(tno);

            //모델 담기
            request.setAttribute("dto", todoDTO);

            // 쿠키 찾기
            Cookie viewTodoCookie = findCookie(request.getCookies(), "viewTodos");

            String todoListString = viewTodoCookie.getValue();

            boolean exist = false;

            if (todoListString != null && todoListString.indexOf(tno + "-" ) >= 0) {
                exist = true;
            }

            log.info("exist: " + exist);

            if (exist) {
                todoListString += tno+"-";
                viewTodoCookie.setValue(todoListString);
                viewTodoCookie.setMaxAge(60*60*24);
                viewTodoCookie.setPath("/");
                response.addCookie(viewTodoCookie);
            }
            request.getRequestDispatcher("/WEB-INF/todo/read.jsp").forward(request, response);
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new ServletException("read error");
        }
    }

    private Cookie findCookie(Cookie[] cookies, String cookieName) {

        Cookie targetcookie = null;

        if(cookies != null && cookies.length > 0) {
            for (Cookie ck:cookies) {
                if(ck.getName().equals(cookieName)) {
                    targetcookie = ck;
                    break;
                }
            }
        }

        if(targetcookie == null) {
            targetcookie = new Cookie(cookieName, "");
            targetcookie.setPath("/");
            targetcookie.setMaxAge(60 * 60 * 24);
        }
        return targetcookie;
    }
}