package com.javageek2026.java8.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsDemo {

    public static void main(String...s) {

        List<String> items = new ArrayList<>();
        for( int i = 1; i <= 5; i++) {
            items.add("item"+i);
        }

        items.stream().forEach( item -> System.out.println(item) );

        List<String> names = Arrays.asList("John", "Jane", "Jack", "Doe", "Smith");
        names.stream().filter( name -> name.startsWith("D")).forEach(System.out::println);

        System.out.println("Serial stream and Parallel stream demo : ");
        List<String> countries = Arrays.asList("India", "USA", "UK", "Germany", "France");

        Stream serialStream = countries.stream();
        Stream parallelStream = countries.parallelStream();
        System.out.println("Serial Stream : ");
        serialStream.forEach(name -> System.out.println(name));

        System.out.println("Parallel Stream : ");
        parallelStream.forEach(name -> System.out.println(name));

        System.out.println("++++++Intermediate and Terminal operations demo++++++");
        List<String> namesList = Arrays.asList("John", "Jane", "Jack","Praveen", "Sam");
        namesList.stream().filter(name -> name.startsWith("P")).forEach(System.out::println);
        int count = (int) namesList.stream().filter(name -> name.startsWith("P")).count();
        System.out.println("Count of names starting with P is : "+count);
        List<String> namesSizeMore4 = namesList.stream().filter( name -> name.length() > 3).toList();
        System.out.println("The names who's length is more than 4: "+namesSizeMore4);

        List<Integer> nameLengths = namesList.stream().map(name -> name.length()).toList();
        System.out.println("The length of the names are : "+nameLengths);

        Map<String, Integer> nameAges = new HashMap<>();
        nameAges.put("John", 30);
        nameAges.put("Jane", 25);
        nameAges.put("Jack", 35);
        nameAges.put("Praveen", 28);

        nameAges = nameAges.entrySet().stream().filter( key -> key.getValue() > 25).collect(Collectors.toMap( Map.Entry::getKey, Map.Entry::getValue));

        System.out.println("The names with age more than 25 are : "+nameAges);

    }
}
