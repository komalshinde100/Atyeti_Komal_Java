package com.bank.FunctionalInterface;

 interface Vehicle {
    void start();

    default void stop() {
        System.out.println("Vehicle is stopped");
    }
}
