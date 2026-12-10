package com.smartclassroom;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BookingService {
    private static final String DATA_DIR = "data";
    private static final String ROOMS_FILE = DATA_DIR + "/classrooms.csv";
    private static final String BOOKINGS_FILE = DATA_DIR + "/bookings.csv";

    private final List<Classroom> classrooms = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private int nextBookingId = 1;

    public void loadData() {
        new File(DATA_DIR).mkdirs();
        loadClassrooms();
        loadBookings();
        if (classrooms.isEmpty()) {
            classrooms.add(new Classroom("C101", "Seminar Hall", 60));
            classrooms.add(new Classroom("C102", "Computer Lab", 40));
            classrooms.add(new Classroom("C103", "Lecture Room", 50));
            saveData();
        }
    }

    private void loadClassrooms() {
        File file = new File(ROOMS_FILE);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] p = line.split(",", -1);
                if (p.length == 3) {
                    classrooms.add(new Classroom(p[0], p[1], Integer.parseInt(p[2])));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Could not read classroom data: " + e.getMessage());
        }
    }

    private void loadBookings() {
        File file = new File(BOOKINGS_FILE);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] p = line.split(",", -1);
                if (p.length == 5) {
                    int id = Integer.parseInt(p[0]);
                    bookings.add(new Booking(id, p[1], p[2], p[3], p[4]));
                    nextBookingId = Math.max(nextBookingId, id + 1);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Could not read booking data: " + e.getMessage());
        }
    }

    public void saveData() {
        new File(DATA_DIR).mkdirs();
        try (PrintWriter out = new PrintWriter(new FileWriter(ROOMS_FILE))) {
            for (Classroom room : classrooms) {
                out.printf("%s,%s,%d%n", clean(room.getId()), clean(room.getName()), room.getCapacity());
            }
        } catch (IOException e) {
            System.out.println("Could not save classrooms: " + e.getMessage());
        }

        try (PrintWriter out = new PrintWriter(new FileWriter(BOOKINGS_FILE))) {
            for (Booking b : bookings) {
                out.printf("%d,%s,%s,%s,%s%n", b.getId(), clean(b.getStudent()),
                        clean(b.getClassroomId()), clean(b.getDate()), clean(b.getTimeSlot()));
            }
        } catch (IOException e) {
            System.out.println("Could not save bookings: " + e.getMessage());
        }
    }

    private String clean(String value) {
        return value.replace(",", " ").replace("\n", " ").replace("\r", " ");
    }

    public void showClassrooms() {
        System.out.println("\nAvailable classrooms:");
        if (classrooms.isEmpty()) {
            System.out.println("No classrooms found.");
            return;
        }
        classrooms.forEach(System.out::println);
    }

    public void bookRoom(String student, String roomId, String date, String slot) {
        Classroom room = findRoom(roomId);
        if (room == null) {
            System.out.println("Classroom ID not found.");
            return;
        }
        if (date.isBlank() || slot.isBlank()) {
            System.out.println("Date and time slot are required.");
            return;
        }
        boolean occupied = bookings.stream().anyMatch(b ->
                b.getClassroomId().equalsIgnoreCase(roomId)
                && b.getDate().equals(date)
                && b.getTimeSlot().equalsIgnoreCase(slot));
        if (occupied) {
            System.out.println("This classroom is already booked for that date and time.");
            return;
        }
        Booking booking = new Booking(nextBookingId++, student, roomId, date, slot);
        bookings.add(booking);
        saveData();
        System.out.println("Booking successful! Your booking ID is " + booking.getId());
    }

    public void showStudentBookings(String student) {
        boolean found = false;
        for (Booking booking : bookings) {
            if (booking.getStudent().equalsIgnoreCase(student)) {
                System.out.println(booking);
                found = true;
            }
        }
        if (!found) System.out.println("You have no bookings.");
    }

    public void cancelBooking(String student, int bookingId) {
        boolean removed = bookings.removeIf(b ->
                b.getId() == bookingId && b.getStudent().equalsIgnoreCase(student));
        if (removed) {
            saveData();
            System.out.println("Booking cancelled successfully.");
        } else {
            System.out.println("Booking not found for your account.");
        }
    }

    public void showAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings have been made.");
            return;
        }
        bookings.forEach(System.out::println);
    }

    public void addClassroom(String id, String name, int capacity) {
        if (id.isBlank() || name.isBlank() || capacity <= 0) {
            System.out.println("Enter a valid ID, name and positive capacity.");
            return;
        }
        if (findRoom(id) != null) {
            System.out.println("A classroom with this ID already exists.");
            return;
        }
        classrooms.add(new Classroom(id, name, capacity));
        saveData();
        System.out.println("Classroom added successfully.");
    }

    private Classroom findRoom(String id) {
        return classrooms.stream()
                .filter(room -> room.getId().equalsIgnoreCase(id))
                .findFirst().orElse(null);
    }
}
