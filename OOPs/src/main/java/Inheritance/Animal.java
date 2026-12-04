package Inheritance;

public class Animal {
    void sound(){
        System.out.println("animal makes sound");
    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("dog barks");
    }
}
