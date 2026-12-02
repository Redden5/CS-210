package week12.HW10;

import java.util.Comparator;
import java.util.Iterator;

public class OrderedMULinkedList<T extends Comparable<T>> extends MULinkedList<T> {

    private Comparator<T> comp;
    public OrderedMULinkedList (Comparator<T> comp) {
        this.comp = comp;
    }

    public void add(T item) {
        if (item == null) return;
        if (contains(item)) return;
        int i = 0;
        Iterator<T> iterator = iterator();
        while (iterator().hasNext()) {
            if (compare(iterator.next(), item) > 0) break;
            i++;
        }
        super.insert(i, item);
    }

    private int compare(T item1, T item2) {
        if (comp == null) {
            return item1.compareTo(item2);
        }
        return 0;
    }

}
