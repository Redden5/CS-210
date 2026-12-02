package week6;

import java.util.Comparator;
import java.util.NoSuchElementException;

public class LinkedPriorityQueue <T extends Comparable<T>> implements LinkedPriorityQueueADT<T> {
    private Node<T> head;
    private Node<T> tail;
    private int count;
    private Comparator<T> comparator;

    public LinkedPriorityQueue () {
        head = null;
        tail = null;
        count = 0;
        comparator = null;
    }


    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public T findMin() {
        if (isEmpty()) throw new NoSuchElementException();
        return head.getData();
    }

    @Override
    public T removeMin() {
        return null;
    }

    @Override
    public void add(T item) {
        if (item == null) return;
        Node<T> newNode = new Node<>(item);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            Node<T> current = head;
            Node<T> previous = null;
            while (current != null && compare(item, current.getData()) < 0) {
                previous = current;
                current = current.getNext();
            }
            if (previous == null) {
                newNode.setNext(head);
                head = newNode;
            } else if (current == null) {
                tail.setNext(newNode);
                tail = newNode;
            } else {
                previous.setNext(newNode);
                newNode.setNext(current);
            }
        }
        count++;
    }

    private int compare(T item1, T item2) {
        if (comparator == null) {
            return item1.compareTo(item2);
        } else {
            return comparator.compare(item1, item2);
        }
    }

    @Override
    public void makeEmpty() {
        head = null;
        tail = null;
        count = 0;
    }
}
