package com.javageek2026.java17.records;

public record Address(String name, String location, String county) {

    public Address(){
        this(null, null, null);
    }
}
