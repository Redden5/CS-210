package week3;

import java.util.Iterator;
import java.util.Objects;

public class ArraySet <T> implements SetADT<T> {

    private final static int DEFAULT_CAPACITY = 50;
    private T [] values;
    private int count;

    public ArraySet() {
        count = 0;
        values = (T []) new Object[DEFAULT_CAPACITY];
    }

    public ArraySet(int capacity) {
        count = 0;
        if (capacity > 0) values = (T []) new Object[capacity];
        else values = (T []) new Object[DEFAULT_CAPACITY];
    }

    @Override
    public void add(T item) {// O(n)
        if (item == null) return;
        if (contains(item)) return;
        if (count == values.length) {
            doubleSize();
        }
        values[count] = item;
        count++;
    }

    private void doubleSize() { //O(n)
        int newCapacity = values.length * 2;
        if (newCapacity <= values.length) throw new OutOfMemoryError();
        T [] newValues = (T []) new Object[newCapacity];
        for (int i = 0; i < count; i++) {
            newValues[i] = values[i];
        }
        values = newValues;
    }

    @Override
    public T remove(T target) {
        for (int i = 0; i < count; i++) {// O(n)
            if (Objects.equals(target, values[i])) {
                return remove(i);
            }
        }
        return null;
    }

    @Override
    public T remove(int index) {// O(n)
        if (index < 0 || index >= count) throw new IndexOutOfBoundsException();
        T toReturn = values[index];
        //values[index] = values[count - 1]; // O(1)
        //count--;

        count--;
        for (int i = index; i < count; i++) { // O(n) <- method has longer runtime
            values[i] = values[i + 1];

        }
        return toReturn;
    }

    @Override
    public void insert(int index, T item) {//O(n)
         if (index < 0 || index > count) throw new IndexOutOfBoundsException(); //1
         if (item == null) return; //1
         if(contains(item)) return; //n
         if (count == values.length) { //1
             doubleSize(); //n
         }

        for (int i = count; i > index; i--) { //n
            values[i] = values[i - 1];
        }
        values[index] = item; //1
        count++; //1

    }

    @Override
    public boolean contains(T target) {// O(n)
        for (int i = 0; i < count; i++) {
            if(Objects.equals(values[i], target)) return true;
        }
        return false;
    }

    @Override
    public boolean isEmpty() {// O(1)
        return count == 0;
    }

    @Override
    public int size() {// O(1)
        return count;
    }

    @Override
    public int length() {// O(1)
        return values.length;
    }

    @Override
    public T get(int index) {// O(1)
        if (index < 0 || index >= count) throw new IndexOutOfBoundsException();
        return values[index];
    }

    @Override
    public SetADT<T> union(SetADT<T> other) { //O()
        SetADT<T> union = new ArraySet<T>();
        for (int i = 0; i < count; i++) {
            union.add(values[i]);
        }
        for (int i = 0; i < other.size(); i++) {
            union.add(other.get(i));
        }

        Iterator<T> iter = iterator();
        while (iter.hasNext()) {
            union.add(iter.next());
        }
        Iterator <T> iterOther = other.iterator();
        while (iterOther.hasNext()) {
            union.add(iterOther.next());
        }
        return union;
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
        return new ArraySetIterator(count, values);
    }
}
