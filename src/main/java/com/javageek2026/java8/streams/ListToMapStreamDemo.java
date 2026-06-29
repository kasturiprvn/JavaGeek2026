package com.javageek2026.java8.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {
    private int id;
    private String name;
    private int age;

    public Employee(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge(){
        return age;
    }
}

public class ListToMapStreamDemo {

        public static void main(String...s ) {
            List<Employee> employeeList = List.of(
                    new Employee(1, "John", 30),
                    new Employee(2, "Jane", 25),
                    new Employee(3, "Jack", 35)
            );

            Map<Integer, String> employeeMap  =employeeList.stream().collect(Collectors.toMap( emp -> emp.getId(), emp -> emp.getName()));
            System.out.println("Employee Map : "+employeeMap);
        }


}
