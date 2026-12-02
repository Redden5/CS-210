package week3;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArraySetIterator<T> implements Iterator<T> {
    private int count;
    private T[] array;
    private int position;

    public ArraySetIterator(int count, T[] values) {
        position = 0;
        this.count = count;
        array = values;
    }

    @Override
    public boolean hasNext() {
        return false;
    }

    @Override
    public T next() {
        if (!hasNext()) throw new NoSuchElementException();
        return array[position++];
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
