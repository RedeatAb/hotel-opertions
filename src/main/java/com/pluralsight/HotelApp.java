package com.pluralsight;

public class HotelApp {
    public static void main(String[] args) {
        // Test Room
        Room room1 = new Room(2, 124.00, false, false);
        Room room2 = new Room(1, 139.00, true, false);
        Room room3 = new Room(1, 139.00, false, true);

        System.out.println("Room 1 available: " + room1.isAvailable()); // true
        System.out.println("Room 2 available: " + room2.isAvailable()); // false
        System.out.println("Room 3 available: " + room3.isAvailable()); // false

        // Test Reservation
        Reservation res1 = new Reservation("king", 3, false);
        Reservation res2 = new Reservation("double", 2, true);

        System.out.println("King price: " + res1.getPrice());             // 139.0
        System.out.println("King total: " + res1.getReservationTotal());  // 417.0
        System.out.println("Double price: " + res2.getPrice());           // about 136.4
        System.out.println("Double total: " + res2.getReservationTotal()); // about 272.8

        // Test Employee
        Employee emp1 = new Employee(101, "Ana", "Housekeeping", 20.00, 38);
        Employee emp2 = new Employee(102, "Ben", "Front Desk", 20.00, 45);

        System.out.println(emp1.getName() + " pay: " + emp1.getTotalPay()); // 760.0
        System.out.println(emp2.getName() + " pay: " + emp2.getTotalPay()); // 950.0
    }
}
