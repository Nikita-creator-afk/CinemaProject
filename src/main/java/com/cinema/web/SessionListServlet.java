package com.cinema.web;

import com.cinema.dao.SessionDao;
import com.cinema.dao.SessionDaoInMemory;
import com.cinema.model.Session;
import com.cinema.util.PageBean;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/sessions")
public class SessionListServlet extends HttpServlet {

    private final SessionDao sessionDao = SessionDaoInMemory.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int pageNum = 1;
        String p = req.getParameter("page");
        if (p != null && !p.isBlank()) {
            try { pageNum = Integer.parseInt(p); } catch (NumberFormatException ignored) { pageNum = 1; }
        }
        if (pageNum < 1) pageNum = 1;

        int pageSize = 10;
        int total = sessionDao.getTotalCount();
        int totalPages = (int) Math.ceil((double) total / pageSize);
        if (totalPages == 0) totalPages = 1;
        if (pageNum > totalPages) pageNum = totalPages;

        List<Session> list = sessionDao.getSessionsByPage(pageNum, pageSize);
        PageBean<Session> bean = new PageBean<>(list, pageNum, pageSize, total);

        req.setAttribute("pageBean", bean);
        req.getRequestDispatcher("/WEB-INF/views/sessions.jsp").forward(req, resp);
    }
}