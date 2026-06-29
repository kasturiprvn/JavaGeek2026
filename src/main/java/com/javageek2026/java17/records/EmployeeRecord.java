package com.javageek2026.java17.records;

public record EmployeeRecord(String name, String location) {

    public Address getAddress(String name, String location, String country) {
        return new Address(name, location, country);
    }
}
