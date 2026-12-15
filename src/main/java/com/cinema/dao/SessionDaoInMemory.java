package com.cinema.dao;

import com.cinema.model.Movie;
import com.cinema.model.Session;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SessionDaoInMemory implements SessionDao {

    private static final SessionDaoInMemory INSTANCE = new SessionDaoInMemory();

    public static SessionDaoInMemory getInstance() {
        return INSTANCE;
    }

    private final List<Movie> movies = new ArrayList<>();
    private final List<Session> sessions = new ArrayList<>();
    private long nextSessionId = 1;

    private SessionDaoInMemory() {
        movies.add(new Movie(1, "Интерстеллар", "Sci-Fi", 169, 2014));
        movies.add(new Movie(2, "Начало", "Thriller", 148, 2010));
        movies.add(new Movie(3, "Матрица", "Sci-Fi", 136, 1999));
        movies.add(new Movie(4, "Дюна", "Sci-Fi", 155, 2021));
        movies.add(new Movie(5, "Оппенгеймер", "Drama", 180, 2023));

        LocalDateTime base = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0);
        for (int i = 0; i < 23; i++) {
            Movie m = movies.get(i % movies.size());
            sessions.add(new Session(
                    nextSessionId++,
                    m.getMovieId(),
                    m.getTitle(),
                    base.plusHours(i * 3L),
                    (i % 4) + 1,
                    BigDecimal.valueOf(500 + i * 50L)
            ));
        }
    }

    @Override
    public List<Session> getSessionsByPage(int pageNum, int pageSize) {
        int from = (pageNum - 1) * pageSize;
        if (from >= sessions.size()) return List.of();
        int to = Math.min(from + pageSize, sessions.size());
        return new ArrayList<>(sessions.subList(from, to));
    }

    @Override
    public int getTotalCount() {
        return sessions.size();
    }

    @Override
    public boolean movieExists(long movieId) {
        return movies.stream().anyMatch(m -> m.getMovieId() == movieId);
    }

    @Override
    public void insert(long movieId, LocalDateTime startTime, int hall, BigDecimal price) {
        Movie m = movies.stream()
                .filter(x -> x.getMovieId() == movieId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Фильм не найден"));
        sessions.add(new Session(
                nextSessionId++,
                movieId,
                m.getTitle(),
                startTime,
                hall,
                price
        ));
    }

    @Override
    public List<Movie> getAllMovies() {
        return new ArrayList<>(movies);
    }
}