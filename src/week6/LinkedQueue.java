package week6;

import java.util.NoSuchElementException;

public class LinkedQueue<T> implements QueueADT<T>{
    private Node<T> head;
    private Node<T> tail;
    private int count;

    public LinkedQueue() {
        head = null;
        tail = null;
        count = 0;
    }


    @Override
    public void enqueue(T item) {//O(1)
        Node<T> newNode = new Node<>(item);
        if (head == null) {
            head = newNode;
        } else {
            tail.setNext(newNode);
        }
        tail = newNode;
        count++;
    }

    @Override
    public T dequeue() {//O(1)
        if (isEmpty()) throw new NoSuchElementException();
        T toReturn = head.getData();
        head = head.getNext();
        if (head == null) tail = null;
        count--;
        return toReturn;
    }

    @Override
    public T first() {//O(1)
        if (isEmpty()) throw new NoSuchElementException();
        return head.getData();
    }

    @Override
    public boolean isEmpty() {//O(1)
        return count == 0;
    }

    @Override
    public int size() {//O(1)
        return count;
    }

    public String toString() {//O(n)
        Node<T> current = head;
        StringBuilder sb = new StringBuilder();
        while (current != null) {
            sb.append(current.getData());
            sb.append(", ");
            current = current.getNext();
        }
        return sb.toString().substring(0, sb.length() - 2);
    }
}
