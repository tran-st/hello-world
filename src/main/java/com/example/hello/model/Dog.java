package com.example.hello.model;

public class Dog extends Animal implements Pet {
    public Breed breed;
    public Dog(String name){
        super(name);
    }

    @Override
    public void speak(){
        System.out.println("Woof.");
    }

    @Override
    public void play(){ System.out.println(name + " plays fetch."); }
}