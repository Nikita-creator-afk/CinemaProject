package com.cinema.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Session {
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private long sessionId;
    private long movieId;
    private String movieTitle;
    private LocalDateTime startTime;
    private int hallNumber;
    private BigDecimal price;

    public Session(long sessionId, long movieId, String movieTitle,
                   LocalDateTime startTime, int hallNumber, BigDecimal price) {
        this.sessionId = sessionId;
        this.movieId = movieId;
        this.movieTitle = movieTitle;
        this.startTime = startTime;
        this.hallNumber = hallNumber;
        this.price = price;
    }

    public long getSessionId() { return sessionId; }
    public long getMovieId() { return movieId; }
    public String getMovieTitle() { return movieTitle; }
    public LocalDateTime getStartTime() { return startTime; }
    public int getHallNumber() { return hallNumber; }
    public BigDecimal getPrice() { return price; }

    public String getFormattedStartTime() {
        return startTime == null ? "—" : startTime.format(FORMATTER);
    }
}