package com.javageek2026.java17.saaledclasses;

public class SealedClassDemo {

    public static void main(String...s) {

        Shape circle = new Circle(5);
        Shape square = new Square(4);
        Shape rectangle = new Rectangle(3, 6);

        System.out.println("Area of Circle: " + circle.area());
        System.out.println("Area of Square: " + square.area() );
        System.out.println("Area of Rectangle: " + rectangle.area());

    }
}
