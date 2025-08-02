package com.example.hello.model;
import java.util.ArrayList;
import java.util.List;

public abstract class Animal{
    protected String name;
    private static int count = 0;
    private static final List<String> allNames = new ArrayList<String>();
    public abstract void speak();

    public Animal(String name){
        if (name.equals("Cat")) {
            throw new IllegalArgumentException("Cat name is illegal.");
        }

        this.name = name;
        Animal.count += 1;
        Animal.allNames.add(name);
    }

    public String getName(){
        return name;
    }

    public static List<String> getNames(){
        return new ArrayList<String>(Animal.allNames);
    }

    public static int getCount(){
        return Animal.count;
    }
}