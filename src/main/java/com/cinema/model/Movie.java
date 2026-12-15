package com.cinema.model;

public class Movie {
    private long movieId;
    private String title;
    private String genre;
    private int durationMin;
    private int releaseYear;

    public Movie(long movieId, String title, String genre, int durationMin, int releaseYear) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.durationMin = durationMin;
        this.releaseYear = releaseYear;
    }

    public long getMovieId() { return movieId; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getDurationMin() { return durationMin; }
    public int getReleaseYear() { return releaseYear; }
}