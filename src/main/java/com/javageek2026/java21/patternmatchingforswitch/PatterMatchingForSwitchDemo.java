package com.javageek2026.java21.patternmatchingforswitch;


public class PatterMatchingForSwitchDemo {

    public static void main(String...s) {

        System.out.println(getObjectType("Kasturi"));
        System.out.println(getObjectType(34));
        System.out.println(getObjectType(null));

    }

    private static String getObjectType(Object object) {

        return switch(object) {
            case String s -> "Object is of type String "+s;
            case Integer i -> "Object is of type Integer "+i;
            case null -> "Object is null.";
            default -> "Unknown object";
        };
    }
}
