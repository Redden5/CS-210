package week6;

public class Node <T> {
    private T data;
    private Node<T> next;


    public Node (T data){
        this.data = data;
        next = null;
    }

    public T getData() {
        return data;
    }

    public void setData (T data) {
        this.data = data;
    }

    public void setNext(Node<T> newNode) {
        next = newNode;
    }

    public Node<T> getNext() {
        return next;
    }

}
