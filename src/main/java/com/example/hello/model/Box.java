package com.example.hello.model;
import java.util.ArrayList;
import java.util.List;

public class Box<T> {
    protected int totalWeight;
    private List<T> items;

    public Box() {
        totalWeight = 0;
        items = new ArrayList<T>();
    }

    public void putInBox(T item) {
        items.add(item);
    }

    public void bradPitt() {
        for (T item : items) {
            System.out.println(item);
        }
    }

    public T get(int index) {
        return items.get(index);
    }
}