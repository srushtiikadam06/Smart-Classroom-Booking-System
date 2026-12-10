package com.smartclassroom;

public class Classroom {
    private final String id;
    private final String name;
    private final int capacity;

    public Classroom(String id, String name, int capacity) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return String.format("%-8s %-24s Capacity: %d", id, name, capacity);
    }
}
