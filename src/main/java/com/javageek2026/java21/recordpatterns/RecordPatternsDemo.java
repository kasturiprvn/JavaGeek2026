package com.javageek2026.java21.recordpatterns;

public class RecordPatternsDemo {

    record Employee(String name, String city){

    };

    public static void main(String...s) {

        printEmployee(new Employee("Praveen", "Amsterdam"));

    }

    public static void printEmployee(Object object){
        if( object instanceof Employee(String name, String city)){
            System.out.println("Employee "+name+" lives in "+city);
        }
    }
}
