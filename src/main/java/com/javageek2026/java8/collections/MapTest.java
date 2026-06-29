package com.javageek2026.java8.collections;

import java.util.HashMap;
import java.util.Map;

public class MapTest {

    public static void main(String...s) {
        Map<String, Integer> map = new HashMap<>();
        map.put("John", 25);
        map.put("Jane", 30);
        map.put("Jack", 28);

        System.out.println("The age of John is: "+map.get("John"));
        System.out.println("The age of Jane is: "+map.get("Jane"));
        System.out.println("The age of Jack is: "+map.get("Jack"));

        System.out.println("The age of Praveen is: "+map.get("Praveen"));
        System.out.println(map.put("Praveen", 35));
        System.out.println(map.put("Praveen", 36));
        System.out.println("The age of Praveen is: "+map.get("Praveen"));

        // Using forEach to iterate over the map
        System.out.println("\nIterating over the map using forEach:");
        map.forEach((name, age) -> System.out.println(name + " is " + age + " years old."));
    }

}
