package com.example.hello.model;

public class Cat extends Animal implements Pet {
    public Cat(String name){
        super(name);
    }

    @Override
    public void speak(){
        System.out.println("Me cat.");
    }

    @Override
    public void play() { System.out.println(name + " plays with yarn lol.");}

    @Override
    public void cuddle(){
        System.out.println(name + " refuses your cuddle. You suffer a scratch.");
    }
}