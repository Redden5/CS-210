package week12.HW10;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class MULinkedList<T> implements MULinkedListADT<T> {
    private MULinkedListNode<T> head;
    private MULinkedListNode<T> tail;
    private int count;

    public MULinkedList() {
        head = null;
        tail = null;
        count = 0;
    }


    @Override
    public void add(T item) {
        if (item == null) return;
        if (contains(item)) return;
        MULinkedListNode<T> newNode = new MULinkedListNode<T>(item);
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
        MULinkedListNode<T> prev = null;
        MULinkedListNode<T> curr = head;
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
        MULinkedListNode<T> newNode = new MULinkedListNode<>(item);
        if (head == null) {
            head = newNode;
            tail = newNode;
            count++;
            return;
        }
        int i = 0;
        MULinkedListNode<T> prev = null;
        MULinkedListNode<T> curr = head;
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
        MULinkedListNode<T> curr = head;
        while (curr != null) {
            if (Objects.equals(curr.getData(), target)) return true;
            curr = curr.getNext();
        }
        return false;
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
    public int length() {
        return count;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index > count) throw new IndexOutOfBoundsException();
        int i = 0;
        MULinkedListNode<T> curr = head;
        while (curr != null && i < index) {
            i++;
            curr = curr.getNext();
        }
        return curr.getData();
    }

    @Override
    public Iterator<T> iterator() {
        return null;
    }

    public MUArray<Object> convertToArray(int size) {
        MUArray<Object> data = new MUArray<>(Object.class, size);
        MULinkedListNode<T> curr = head;
        int i = 0;

        while (curr != null) {
            data.addAt(curr.getData(), i);
            i++;
            curr = curr.getNext();
        }
        return data;
    }

    public void writeToFile(String fileName) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
            MULinkedListNode<T> curr = head;
            while (curr != null) {
                bw.write(curr.toString());
                curr = curr.getNext();
            }
            bw.flush();
            bw.close();
        } catch (IOException e) {
            System.out.println("Invalid file");
        }

    }
}
