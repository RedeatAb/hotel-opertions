package com.pluralsight;

public class Reservation {
    // Reservation info
    private String roomType; // "king" or "double"
    private int numberOfNights;
    private boolean weekend;

    // Set all fields
    public Reservation(String roomType, int numberOfNights, boolean weekend) {
        this.roomType = roomType;
        this.numberOfNights = numberOfNights;
        this.weekend = weekend;
    }

    // Getters and setters
    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public int getNumberOfNights() {
        return numberOfNights;
    }

    public void setNumberOfNights(int numberOfNights) {
        this.numberOfNights = numberOfNights;
    }

    public boolean isWeekend() {
        return weekend;
    }

    public void setWeekend(boolean weekend) {
        this.weekend = weekend;
    }

    // Nightly price
    public double getPrice() {
        double price;

        // Pick price by room type
        if (roomType.equals("king")) {
            price = 139.00;
        } else {
            price = 124.00;
        }

        // Add 10% on weekends
        if (weekend) {
            price = price * 1.10;
        }

        return price;
    }

    // Price x nights
    public double getReservationTotal() {
        double total = getPrice() * numberOfNights;
        return total;
    }
}

