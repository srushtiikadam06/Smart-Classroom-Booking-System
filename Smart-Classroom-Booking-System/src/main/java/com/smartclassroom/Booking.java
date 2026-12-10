package com.smartclassroom;

public class Booking {
    private final int id;
    private final String student;
    private final String classroomId;
    private final String date;
    private final String timeSlot;

    public Booking(int id, String student, String classroomId, String date, String timeSlot) {
        this.id = id;
        this.student = student;
        this.classroomId = classroomId;
        this.date = date;
        this.timeSlot = timeSlot;
    }

    public int getId() { return id; }
    public String getStudent() { return student; }
    public String getClassroomId() { return classroomId; }
    public String getDate() { return date; }
    public String getTimeSlot() { return timeSlot; }

    @Override
    public String toString() {
        return String.format("Booking #%d | Student: %s | Room: %s | Date: %s | Slot: %s",
                id, student, classroomId, date, timeSlot);
    }
}
