package org.example;

public class Parent{
    public final void displayMessage(){
    System.out.println("This is a final method");
    }
}
class Child extends Parent{
    void displayMessage(){
        System.out.println("Another a method ");
    }
}


