package com.recharge;

import java.util.Scanner;

public class Mainapp{

    static Scanner sc = new Scanner(System.in);
    static BookingDAO dao = new BookingDAO();

    public static void main(String[] args) {
        while(true) {
            System.out.println("\n--- Movie Ticket Booking System ---");
            System.out.println("1. Add Movie");
            System.out.println("2. View Movies");
            System.out.println("3. Book Tickets");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {
                case 1:
                    System.out.print("Movie Name: "); String name = sc.nextLine();
                    System.out.print("Genre: "); String genre = sc.nextLine();
                    System.out.print("Total Seats: "); int seats = sc.nextInt();
                    dao.addMovie(name, genre, seats);
                    break;
                case 2: dao.viewMovies(); break;
                case 3:
                    System.out.print("Movie ID: "); int movieId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Customer Name: "); String cust = sc.nextLine();
                    System.out.print("Seats to Book: "); int bookSeats = sc.nextInt();
                    dao.bookTickets(movieId, cust, bookSeats);
                    break;
                case 4: dao.viewBookings(); break;
                case 5:
                    System.out.println("Exiting... Bye!"); System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }
}