package com.example.stack;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class IntStack {
    private final List<Integer> items = new ArrayList<>();

    public void push(int value) {
        items.add(value);
    }

    /** Removes and returns the top value. Throws NoSuchElementException when the stack is empty. */
    public int pop() {
        if (items.isEmpty()) {
            throw new NoSuchElementException("pop on an empty stack");
        }
        return items.remove(items.size() - 1);
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.size() == 1;
    }
}
