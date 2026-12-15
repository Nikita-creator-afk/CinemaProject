package com.cinema.web;

import com.cinema.dao.SessionDao;
import com.cinema.dao.SessionDaoInMemory;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/sessions/add")
public class AddSessionServlet extends HttpServlet {

    private final SessionDao sessionDao = SessionDaoInMemory.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("movies", sessionDao.getAllMovies());
        req.getRequestDispatcher("/WEB-INF/views/addSession.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String movieIdStr = req.getParameter("movieId");
        String startTimeStr = req.getParameter("startTime");
        String hallStr = req.getParameter("hallNumber");
        String priceStr = req.getParameter("price");

        Map<String, String> errors = new HashMap<>();
        Map<String, String> form = new HashMap<>();
        form.put("movieId", movieIdStr);
        form.put("startTime", startTimeStr);
        form.put("hallNumber", hallStr);
        form.put("price", priceStr);

        long movieId = 0;
        if (blank(movieIdStr)) {
            errors.put("movieId", "Выберите фильм");
        } else {
            try {
                movieId = Long.parseLong(movieIdStr);
                if (!sessionDao.movieExists(movieId)) {
                    errors.put("movieId", "Фильм не найден");
                }
            } catch (NumberFormatException e) {
                errors.put("movieId", "Некорректный ID фильма");
            }
        }

        LocalDateTime startTime = null;
        if (blank(startTimeStr)) {
            errors.put("startTime", "Укажите дату и время");
        } else {
            try {
                startTime = LocalDateTime.parse(startTimeStr);
                if (startTime.isBefore(LocalDateTime.now())) {
                    errors.put("startTime", "Время сеанса должно быть в будущем");
                }
            } catch (DateTimeParseException e) {
                errors.put("startTime", "Неверный формат даты/времени");
            }
        }

        int hall = 0;
        if (blank(hallStr)) {
            errors.put("hallNumber", "Укажите зал");
        } else {
            try {
                hall = Integer.parseInt(hallStr);
                if (hall < 1 || hall > 20) {
                    errors.put("hallNumber", "Зал от 1 до 20");
                }
            } catch (NumberFormatException e) {
                errors.put("hallNumber", "Номер зала должен быть числом");
            }
        }

        BigDecimal price = null;
        if (blank(priceStr)) {
            errors.put("price", "Укажите цену");
        } else {
            try {
                price = new BigDecimal(priceStr.replace(',', '.'));
                if (price.compareTo(BigDecimal.ZERO) < 0) {
                    errors.put("price", "Цена не может быть отрицательной");
                }
            } catch (NumberFormatException e) {
                errors.put("price", "Цена должна быть числом");
            }
        }

        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            req.setAttribute("form", form);
            req.setAttribute("movies", sessionDao.getAllMovies());
            req.getRequestDispatcher("/WEB-INF/views/addSession.jsp").forward(req, resp);
            return;
        }

        sessionDao.insert(movieId, startTime, hall, price);
        resp.sendRedirect(req.getContextPath() + "/sessions");
    }

    private boolean blank(String s) {
        return s == null || s.trim().isEmpty();
    }
}