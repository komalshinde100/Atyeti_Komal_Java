package Abstraction;

class Laptop extends RAM {
    void startLaptop(){
        assembled();
        System.out.println("laptop started");
    }
    protected void assembled(){
        System.out.println("ram assembled in laptop");
        startRAM();
    }
}
