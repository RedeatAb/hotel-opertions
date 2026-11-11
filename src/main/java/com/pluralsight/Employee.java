package com.pluralsight;

public class Employee {

        // Employee info
        private int employeeId;
        private String name;
        private String department;
        private double payRate;
        private double hoursWorked;

        // Set all fields
        public Employee(int employeeId, String name, String department, double payRate, double hoursWorked) {
            this.employeeId = employeeId;
            this.name = name;
            this.department = department;
            this.payRate = payRate;
            this.hoursWorked = hoursWorked;
        }

        // Getters
        public int getEmployeeId() {
            return employeeId;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public double getPayRate() {
            return payRate;
        }

        public double getHoursWorked() {
            return hoursWorked;
        }

        // Up to 40 hours
        public double getRegularHours() {
            if (hoursWorked > 40) {
                return 40;
            } else {
                return hoursWorked;
            }
        }

        // Hours over 40
        public double getOvertimeHours() {
            if (hoursWorked > 40) {
                return hoursWorked - 40;
            } else {
                return 0;
            }
        }

        // Regular pay + overtime pay (1.5x)
        public double getTotalPay() {
            double regularPay = getRegularHours() * payRate;
            double overtimePay = getOvertimeHours() * payRate * 1.5;
            return regularPay + overtimePay;
        }

}
