package week4;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class LinkedSet <T> implements SetADT<T> {

    private Node<T> head;
    private Node<T> tail;
    private int count;

    public LinkedSet() {
        head = null;
        tail = null;
        count = 0;
    }

    @Override
    public void add(T item) {
        if (item == null) return;
        if (contains(item)) return;
        Node<T> newNode = new Node<T>(item);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
        count++;
    }

    @Override
    public T remove(T target) {//O(n)
        if (target == null) return null;
        if (isEmpty()) throw new NoSuchElementException();
        Node<T> prev = null;
        Node<T> curr = head;
        while (curr != null && !Objects.equals(curr.getData(), target)) {
            prev = curr;
            curr = curr.getNext();
        }
        if (curr == null) return null;
        T toReturn = curr.getData();
        if (prev == null) {
            head = curr.getNext();
            if (count == 1) {
                tail = head;
            }
        } else {
            prev.setNext(curr.getNext());
            if (tail == curr) {
                tail = prev;
            }
        }

        count--;
        return toReturn;
    }

    @Override
    public T remove(int index) {
        return null;
    }

    @Override
    public void insert(int index, T item) {//O(n)
        if (index < 0 || index > count) throw new IndexOutOfBoundsException();
        if (item == null) return;
        if (contains(item)) return;
        Node<T> newNode = new Node<>(item);
        if (head == null) {
            head = newNode;
            tail = newNode;
            count++;
            return;
        }

        int i = 0;
        Node<T> prev = null;
        Node<T> curr = head;
        while (i < index) {
            i++;
            prev = curr;
            curr = curr.getNext();
        }
        if (curr == null) {
            tail.setNext(newNode);
            tail = newNode;
        } else if (prev == null) {
            newNode.setNext(head);
            head = newNode;
        } else {
            prev.setNext(newNode);
            newNode.setNext(curr);
        }
        count++;

    }

    @Override
    public boolean contains(T target) {//O(n)
        if (target == null) return true;
        Node<T> curr = head;
        while(curr != null) {
            if (Objects.equals(curr.getData(), target)) return true;
            curr = curr.getNext();
        }
        return false;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }//O(1)

    @Override
    public int size() {
        return count;
    }//O(1)

    @Override
    public int length() {
        return count;
    }//O(1)

    @Override
    public T get(int index) {//O(n)
        if (index < 0 || index >= count) throw new IndexOutOfBoundsException();
        int i = 0;
        Node<T> curr = head;
        while(curr != null && i < index) {
            i++;
            curr = curr.getNext();
        }
        return curr.getData();
    }

    @Override
    public SetADT<T> union(SetADT<T> other) {
        return null;
    }

    @Override
    public SetADT<T> intersection(SetADT<T> other) {
        return null;
    }

    @Override
    public SetADT<T> difference(SetADT<T> other) {
        return null;
    }

    @Override
    public Iterator<T> iterator() {
        return new LinkedSetIterator<T>(head);
    }
}
