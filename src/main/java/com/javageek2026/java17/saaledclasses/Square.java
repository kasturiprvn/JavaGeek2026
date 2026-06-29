package com.javageek2026.java17.saaledclasses;

final public class Square implements Shape {
    private final double side;
    public Square(double side) {
        this.side = side;
    }
    public double area() {
        return side * side;
    }
}
