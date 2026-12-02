package week6;

public interface QueueADT<T> {

    void enqueue(T item);
    T dequeue();
    T first();
    boolean isEmpty();
    int size();
}
