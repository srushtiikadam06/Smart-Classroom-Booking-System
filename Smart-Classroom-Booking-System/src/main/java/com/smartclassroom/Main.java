package com.smartclassroom;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookingService service = new BookingService();
        service.loadData();

        System.out.println("======================================");
        System.out.println("     SMART CLASSROOM BOOKING SYSTEM");
        System.out.println("======================================");

        boolean running = true;
        while (running) {
            System.out.println("\n1. Student login");
            System.out.println("2. Admin login");
            System.out.println("3. Exit");
            int choice = Input.readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1 -> studentMenu(scanner, service);
                case 2 -> adminMenu(scanner, service);
                case 3 -> {
                    service.saveData();
                    running = false;
                    System.out.println("Thank you for using the system!");
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void studentMenu(Scanner scanner, BookingService service) {
        String student = Input.readLine(scanner, "Enter your student name: ").trim();
        if (student.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- STUDENT MENU (" + student + ") ---");
            System.out.println("1. View classrooms");
            System.out.println("2. Book a classroom");
            System.out.println("3. View my bookings");
            System.out.println("4. Cancel a booking");
            System.out.println("5. Logout");
            int choice = Input.readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1 -> service.showClassrooms();
                case 2 -> {
                    String roomId = Input.readLine(scanner, "Enter classroom ID: ").trim();
                    String date = Input.readLine(scanner, "Enter date (YYYY-MM-DD): ").trim();
                    String slot = Input.readLine(scanner, "Enter time slot (e.g. 10:00-11:00): ").trim();
                    service.bookRoom(student, roomId, date, slot);
                }
                case 3 -> service.showStudentBookings(student);
                case 4 -> {
                    int bookingId = Input.readInt(scanner, "Enter booking ID to cancel: ");
                    service.cancelBooking(student, bookingId);
                }
                case 5 -> loggedIn = false;
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void adminMenu(Scanner scanner, BookingService service) {
        String password = Input.readLine(scanner, "Enter demo admin password: ");
        if (!"admin123".equals(password)) {
            System.out.println("Incorrect password.");
            return;
        }

        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. View all bookings");
            System.out.println("2. View classrooms");
            System.out.println("3. Add classroom");
            System.out.println("4. Logout");
            int choice = Input.readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1 -> service.showAllBookings();
                case 2 -> service.showClassrooms();
                case 3 -> {
                    String id = Input.readLine(scanner, "New classroom ID: ").trim();
                    String name = Input.readLine(scanner, "Classroom name: ").trim();
                    int capacity = Input.readInt(scanner, "Seating capacity: ");
                    service.addClassroom(id, name, capacity);
                }
                case 4 -> loggedIn = false;
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }
}
