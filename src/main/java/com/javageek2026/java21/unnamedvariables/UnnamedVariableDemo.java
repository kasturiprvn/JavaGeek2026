package com.javageek2026.java21.unnamedvariables;

public class UnnamedVariableDemo {

    public record User(int id, String name, String email) {
        // This is a record class that defines a User with two fields: name and email
    }

    public static void processUser(Object object) {

        if(object instanceof User(int id, String _, String email)) {
            System.out.print("User id is : " + id);
            System.out.println(" User email is : " + email);
        }
    }

    public static void main(String...s ) {
        User user = new User(1, "John Doe", "user@gmail.com");
        processUser(user);
    }
}
