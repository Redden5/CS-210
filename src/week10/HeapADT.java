package week10;

import java.util.ArrayList;

public interface HeapADT<T extends Comparable<T>> {

    void addElement(T element);
    T removeMin();
    T findMin();
    int size();
    boolean isEmpty();
    ArrayList<T> heapSort();

}
