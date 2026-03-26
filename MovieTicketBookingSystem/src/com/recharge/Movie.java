package com.recharge;

public class Movie {
    private int movieId;
    private String name;
    private String genre;
    private int totalSeats;

    public Movie() {}

    public Movie(int movieId, String name, String genre, int totalSeats) {
        this.movieId = movieId;
        this.name = name;
        this.genre = genre;
        this.totalSeats = totalSeats;
    }

    // Getters and Setters
    public int getMovieId() { return movieId; }
    public void setMovieId(int movieId) { this.movieId = movieId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
}