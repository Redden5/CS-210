package week5;

import java.util.ArrayList;

public class CustomStack<T> implements StackADT<T> {
private ArrayList<T> stack;

    public CustomStack(ArrayList<T> stack) {
        this.stack = stack;
    }


    @Override
    public void push(T obj) {
        stack.add(obj);
    }

    @Override
    public T pop() {
        return stack.removeLast();
    }

    @Override
    public T peek() {
        return stack.getLast();
    }

    @Override
    public boolean isEmpty(T obj) {
        return stack.isEmpty();
    }

    @Override
    public int size() {
        return stack.size();
    }
}
