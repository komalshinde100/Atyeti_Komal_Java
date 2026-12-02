package Abstraction;

public class Mobile extends RAM{
    void startMobile(){
        assembled();
        System.out.println("mobile started successfully");
    }
    protected void assembled(){
        System.out.println("ram assembled in mobile successfully");
        startRAM();
    }
}
