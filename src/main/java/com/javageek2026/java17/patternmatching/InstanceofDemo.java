package com.javageek2026.java17.patternmatching;

public class InstanceofDemo {

    public void getObjectType(Object type){

        if(type instanceof  String s) {
            System.out.println("The object type is String and the values is: " + s);
        }else if ( type instanceof  Integer i){
            System.out.println("The object type is Integer and the values is: " + i);
        } else {
            System.out.println("The objec type is unknown.");
        }
    }

    public static void main(String...s) {
        InstanceofDemo demo = new InstanceofDemo();
        demo.getObjectType("Praveen Kasturi");
        demo.getObjectType(45);
    }


}
