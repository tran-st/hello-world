package com.example.hello.model;
public interface Pet{
    void play();
    default void cuddle(){
        System.out.println(getName() + " cuddles with you.");
    }

    String getName();
}