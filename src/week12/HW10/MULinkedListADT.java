package week12.HW10;

import java.util.Iterator;

public interface MULinkedListADT<T> {

    /**
     * Add an element to the set if the item does not exist
     * @param item
     */
    void add (T item);

    /**
     * Remove target from the list if it is not empty and target exists in the list
     * @param target
     * @return
     */
    T remove (T target);

    /**
     * Remove target index from the set if the index is in range
     * @param index
     * @return
     */
    T remove (int index);

    /**
     * Add item to the specific index if it is in range
     * @param index
     * @param item
     */
    void insert (int index, T item);

    /**
     * Check if the target is in the list
     * @param target
     * @return
     */
    boolean contains (T target);

    /**
     * Check if the list is empty
     * @return
     */
    boolean isEmpty();

    /**
     * Return the size of the set/ how many elements are in the set
     * @return
     */
    int size();

    /**
     * Return the reserved space for the set/ how many spaces are reserved
     * @return
     */
    int length();

    /**
     * Return the element in the index position of the index is in range
     * @param index
     * @return
     */
    T get (int index);

    /**
     *
     */
    Iterator<T> iterator();

}
