package com.pluralsight;

public class Room {
    // Room info
    private int numberOfBeds;
    private double price;
    private boolean occupied;
    private boolean dirty;

    // Set all fields
    public Room(int numberOfBeds, double price, boolean occupied, boolean dirty) {
        this.numberOfBeds = numberOfBeds;
        this.price = price;
        this.occupied = occupied;
        this.dirty = dirty;
    }

    // Getters
    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public double getPrice() {
        return price;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public boolean isDirty() {
        return dirty;
    }

    // Available if not occupied and not dirty
    public boolean isAvailable() {
        if (occupied == false && dirty == false) {
            return true;
        } else {
            return false;
        }
    }

    // Guest checks in: room becomes occupied and dirty
    public void checkIn() {
        if (isAvailable()) {
            occupied = true;
            dirty = true;
        } else {
            System.out.println("Room is not available.");
        }
    }

    // Guest checks out: room is empty but still dirty
    public void checkOut() {
        occupied = false;
    }

    // Housekeeper cleans the room
    public void cleanRoom() {
        dirty = false;
    }
}