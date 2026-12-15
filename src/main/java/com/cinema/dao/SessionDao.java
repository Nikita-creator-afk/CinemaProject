package com.cinema.dao;

import com.cinema.model.Movie;
import com.cinema.model.Session;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface SessionDao {
    List<Session> getSessionsByPage(int pageNum, int pageSize);
    int getTotalCount();
    boolean movieExists(long movieId);
    void insert(long movieId, LocalDateTime startTime, int hall, BigDecimal price);
    List<Movie> getAllMovies();
}