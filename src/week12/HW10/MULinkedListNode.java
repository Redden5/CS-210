package week12.HW10;

public class MULinkedListNode <T>{
    private T data;
    String toCompare;
    private MULinkedListNode<T> next;
    public MULinkedListNode (T data) {
        this.data = data;
    }
    public MULinkedListNode (T data, MULinkedListNode<T> next) {
        this.data = data;
        this.next = next;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public MULinkedListNode<T> getNext() {
        return next;
    }

    public void setNext(MULinkedListNode<T> node) {
        this.next = node;
    }

    public void setToCompare(String title) {
        this.toCompare = title;
    }
}
