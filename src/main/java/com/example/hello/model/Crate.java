package com.example.hello.model;
import java.util.ArrayList;
import java.util.List;

public class Crate<T> {
    private List<T> items = new ArrayList<T>();
    public void pack(T item) { items.add(item); }
    public List<T> unPackItems() { return items; }
    public T peek() {
        if (items.isEmpty()) {
            return null;
        }

        return items.getLast();
    }
    public T pop() {
        if (items.isEmpty()) {
            return null;
        }

        T item = items.getLast();
        items.removeLast();

        return item;
    }
}