package com.recharge;

public class Booking {
    private int bookingId;
    private int movieId;
    private String customerName;
    private int seatsBooked;

    public Booking() {}

    public Booking(int bookingId, int movieId, String customerName, int seatsBooked) {
        this.bookingId = bookingId;
        this.movieId = movieId;
        this.customerName = customerName;
        this.seatsBooked = seatsBooked;
    }

    // Getters and setters
    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public int getMovieId() { return movieId; }
    public void setMovieId(int movieId) { this.movieId = movieId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public int getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(int seatsBooked) { this.seatsBooked = seatsBooked; }
}