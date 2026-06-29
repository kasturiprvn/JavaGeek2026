package com.javageek2026.java8.streams;

import java.util.Optional;
import java.util.stream.Stream;

public class MinMaxDemo {

    public static void main(String...s) {

        Stream<Integer> stream1 = Stream.of(12,3,67,8,9,56);
        Optional minValue = stream1.min( (a , b) -> a > b ? 1 : -1 );
        if(minValue.isPresent())
            System.out.println("Minimum value is : "+minValue.get());

        Stream<Integer> stream2 = Stream.of(12,3,67,8,9,56);

        Optional maxValue = stream2.max( (a, b) -> a > b ? 1 : -1 );
        if(maxValue.isPresent())
            System.out.println("Maximum value is : "+maxValue.get());

    }
}
