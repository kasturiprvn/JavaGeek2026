package com.javageek2026.java8.lamba;

@FunctionalInterface
interface AdditionOfNumbers{
     int add(int a, int b);
}

@FunctionalInterface
interface  MyInterface{
     void getSquareValueofTheNumber(int number);
}


public class LambaDemo {

    public static void main(String...s){

        AdditionOfNumbers additionOfNumbers =  (x, y ) -> x + y;
        System.out.println("Addition of 10 and 20 is : " + additionOfNumbers.add(10, 20));
        System.out.println("Addition of 123 and 254 is : "+ additionOfNumbers.add(123, 254));

        Runnable runnable = () -> System.out.println("This is a Runnable using Lambda Expression");
        Thread thread = new Thread(runnable);
        thread.start();

        MyInterface myInterface =  number -> {
            int result = number * number;
            System.out.println("The square of the number is : "+result);
        };

        myInterface.getSquareValueofTheNumber(5);

    }


}
