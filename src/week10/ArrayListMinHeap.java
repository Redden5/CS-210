package week10;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.NoSuchElementException;

public class ArrayListMinHeap <T extends Comparable<T>> implements HeapADT<T> {

    ArrayList<T> heap;
    Comparator<T> comparator;

    public ArrayListMinHeap() {
        comparator = null;
        heap = new ArrayList<>();
    }


    public ArrayListMinHeap(Comparator<T> comparator) {
        this.comparator = comparator;
        heap = new ArrayList<>();
    }

    @Override
    public void addElement(T element) {//O(logn)
        if (element == null) return;
        heap.add(element);
        heapifyAdd(heap.size() - 1);
    }

    private void heapifyAdd(int position) {//O(logn)
        if (position == 0) return;
        int parentIndex = parent(position);
        if (heap.get(position).compareTo(heap.get(parentIndex)) < 0) {
            T temp = heap.get(position);
            heap.set(position, heap.get(parentIndex));
            heap.set(parentIndex, temp);
            heapifyAdd(parentIndex);
        }
    }

    private int parent(int position) {//O(1)
        return (position - 1) / 2;
    }

    @Override
    public T removeMin() {//(logn)
        if (heap.isEmpty()) throw new NoSuchElementException();
        T toReturn = heap.get(0);
        T lastElement = heap.get(heap.size() - 1);
        heap.set(0, lastElement);
        heap.remove(heap.size() - 1);
        heapifyRemove(0);
        return toReturn;
    }

    private void heapifyRemove(int position) {//O(logn)
        int smallestChildIndex = findSmallestChild(position);
        if (smallestChildIndex == position) return;
        T temp = heap.get(position);
        heap.set(position, heap.get(smallestChildIndex));
        heap.set(smallestChildIndex, temp);
        heapifyRemove(smallestChildIndex);
    }

    private int findSmallestChild(int position) {
        int toReturn = position;
        if (left(position) < heap.size() && heap.get(left(position)).compareTo(heap.get(toReturn)) < 0) {
            toReturn = left(position);
        }
        if (right(position) < heap.size() && heap.get(right(position)).compareTo(heap.get(toReturn)) < 0) {
            toReturn = right(position);
        }
        return toReturn;
    }

    private int right(int position) {//O(1)
        return (position + 1) /2;
    }

    private int left(int position) {//O(1)
        return (position * 2) + 1;

    }

    @Override
    public T findMin() {
        if (heap.isEmpty()) throw new NoSuchElementException();
        return heap.get(0);
    }

    @Override
    public int size() {
        return heap.size();
    }

    @Override
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    @Override
    public ArrayList<T> heapSort() {
        ArrayListMinHeap<T> temp = new ArrayListMinHeap<>();
        while (!isEmpty()) {
            temp.addElement(removeMin());
        }
        this.heap = temp.heap;
        ArrayList<T> toReturn = new ArrayList<>(this.heap);
        return toReturn;
    }
}
