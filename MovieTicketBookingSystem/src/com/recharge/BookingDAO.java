package com.recharge;

import java.sql.*;

public class BookingDAO {

    public void addMovie(String name, String genre, int totalSeats) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO movies(name, genre, total_seats) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, genre);
            ps.setInt(3, totalSeats);
            ps.executeUpdate();
            System.out.println("Movie added!");
        } catch(Exception e) { e.printStackTrace(); }
    }

    public void viewMovies() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM movies";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            System.out.println("\nMovie List:");
            while(rs.next()) {
                System.out.println(rs.getInt("movie_id") + " | " +
                                   rs.getString("name") + " | " +
                                   rs.getString("genre") + " | Seats: " +
                                   rs.getInt("total_seats"));
            }
        } catch(Exception e) { e.printStackTrace(); }
    }

    public void bookTickets(int movieId, String customerName, int seats) {
        try (Connection con = DBConnection.getConnection()) {
            String checkSql = "SELECT total_seats FROM movies WHERE movie_id=?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, movieId);
            ResultSet rs = checkPs.executeQuery();

            if(rs.next()) {
                int available = rs.getInt("total_seats");
                if(seats > available) {
                    System.out.println("Not enough seats! Only " + available + " left.");
                    return;
                }
            } else {
                System.out.println("Movie not found!");
                return;
            }

            String insertSql = "INSERT INTO bookings(movie_id, customer_name, seats_booked) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(insertSql);
            ps.setInt(1, movieId);
            ps.setString(2, customerName);
            ps.setInt(3, seats);
            ps.executeUpdate();

            String updateSql = "UPDATE movies SET total_seats = total_seats - ? WHERE movie_id=?";
            PreparedStatement updatePs = con.prepareStatement(updateSql);
            updatePs.setInt(1, seats);
            updatePs.setInt(2, movieId);
            updatePs.executeUpdate();

            System.out.println("Booking successful!");
        } catch(Exception e) { e.printStackTrace(); }
    }

    public void viewBookings() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT b.booking_id, b.customer_name, b.seats_booked, m.name AS movie_name " +
                         "FROM bookings b JOIN movies m ON b.movie_id = m.movie_id";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            System.out.println("\nBookings:");
            while(rs.next()) {
                System.out.println(rs.getInt("booking_id") + " | " +
                                   rs.getString("customer_name") + " | " +
                                   rs.getInt("seats_booked") + " | Movie: " +
                                   rs.getString("movie_name"));
            }
        } catch(Exception e) { e.printStackTrace(); }
    }
}
