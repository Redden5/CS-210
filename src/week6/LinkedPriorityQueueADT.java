package week6;

public interface LinkedPriorityQueueADT <T> {
    boolean isEmpty();
    int size();
    T findMin();
    T removeMin();
    void add(T item);
    void makeEmpty();
}
