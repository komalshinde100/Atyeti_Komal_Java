package Abstraction;

abstract class RAM {
    void startRAM(){
        System.out.println("ram is ready to use");
    }
    abstract protected void assembled();
}



//PARENT CLASS IS RAM;
// CHILD CLASSES ARE MOBILE AND LAPTOP

//Method overriding in Java happens when a subclass
// (child class) provides
// its own specific implementation for a method
// that is already defined in its superclass (parent class).
// It is used to achieve runtime polymorphism

