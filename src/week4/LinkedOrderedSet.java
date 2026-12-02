package week4;

import java.util.Comparator;
import java.util.Iterator;

public class LinkedOrderedSet<T extends Comparable<T>> extends LinkedSet<T> {


    private Comparator<T> comp;
    public LinkedOrderedSet(){
        comp = null;
    }
    public LinkedOrderedSet(Comparator<T> comp) {
        this.comp = comp;
    }

    @Override
    public void insert(int index, T item) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void add(T item) {

        if (item == null) return;
        if (contains(item)) return;
        int i = 0;
        Iterator<T> iterator = iterator();
        while(iterator().hasNext()) {
            if (compare(iterator.next(), item) > 0) break;
            i++;
        }
        super.insert(i, item);
    }

    private int compare(T item, T item2) {
        if (comp == null) {
            return item.compareTo(item2);
        }
        return 0;
    }
}
