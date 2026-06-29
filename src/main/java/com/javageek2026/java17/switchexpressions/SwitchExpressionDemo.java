package com.javageek2026.java17.switchexpressions;

public class SwitchExpressionDemo {

    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    public static String getDayType(Day day) {

        String dayType = switch (day) {
            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY -> "Weekday";
            case SATURDAY -> "Weekend";
            default -> "Unknow day";
        };

        return dayType;
    }

    public static String getObjectType(Object object) {
        String  objectType = switch(object) {
            case String s when s.length() > 10 -> "The sting is largger than 10 character: " + s; // pattern matching with guard condition
            case String s -> "The string is short :"+ s; // pattern matching without guard condition. s is patter
            case Integer i when i > 100 -> "The number is > 100: " + i;
            default -> " Unknow object type";
        };
        return objectType;
    }

    public static void main(String...s) {
        System.out.println("Day type for Monday: " + getDayType(Day.MONDAY));
        System.out.println("Day type for sunday: " + getDayType(Day.SUNDAY));
        System.out.println(getObjectType("Hello World"));
        System.out.println(getObjectType("Hi"));
        System.out.println(getObjectType(150));

    }
}
