package com.javageek2026.java21.sequencecollections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {

    public static void main(String...s) {

        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("JavaScript");

        System.out.println("Fist element before: " + list.getFirst());
        System.out.println("Last element before: " + list.getLast());

        list.addFirst("C++");
        list.addLast("Go");

        System.out.println("Fist element after: " + list.getFirst());
        System.out.println("Last element after: " + list.getLast());


    }
}
