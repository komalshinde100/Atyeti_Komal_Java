package com.bank.FunctionalInterface;

public class Student {
    int id;
    String name;

    void display(){
        System.out.println(id);
        System.out.println(name);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.id= 101;
        s1.name = "Komal";

        s1.display();
    }
}


//This one program introduces:
//- Class and object
//- Instance variables
//- Object references
//- Methods
//- new keyword
//- Calling a method using an object



