package com.javageek2026.java8.streams;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicatesInListDemo {

    public static void main(String...s) {

        List<String> names = List.of("John", "Jane", "Jack", "John", "Doe", "Jane");

        Set<String> uniqueNames = new HashSet<>();

        List<String> duplicateNames = names.stream().filter(name -> !uniqueNames.add(name)).distinct().collect(Collectors.toList());
        System.out.println("The duplicate names are: "+duplicateNames);


    }
}
