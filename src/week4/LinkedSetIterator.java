package week4;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedSetIterator<T> implements Iterator<T> {

    private Node<T> current;
    public LinkedSetIterator(Node<T> head) {
        current = head;
    }

    @Override
    public boolean hasNext() {//O(1)
        return current != null;
    }

    @Override
    public T next() {//O(1)
        if(!hasNext()) throw new NoSuchElementException();
        T toReturn = current.getData();
        current = current.getNext();
        return toReturn;
    }


}
