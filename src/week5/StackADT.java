package week5;

public interface StackADT<T> {
    public void push(T obj);
    public T pop();
    public T peek();
    public boolean isEmpty(T obj);
    public int size();

}
