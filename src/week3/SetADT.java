package week3;

import java.util.Iterator;

public interface SetADT <T> {

    /**
     * Add element to the set if the item does not exist
     * @param item
     */
    void add(T item);

    /**
     * Remove target from the set if the set is not empty and target exists in the set
     * @param target
     */
    T remove(T target);

    /**
     * Remove target index from the set if the index is in the range
     * @param index
     * @return
     */
    T remove(int index);

    /**
     * Add item to the specific index if index is in the range
     * @param index
     * @param item
     */
    void insert(int index, T item);

    /**
     * Check whether the target is in the set
     * @param target
     * @return
     */
    boolean contains(T target);

    /**
     * Check if the set is empty
     * @return
     */
    boolean isEmpty();

    /**
     * Return the size of the set - how many elements are in the set
     * @return
     */
    int size();

    /**
     * Return the reserved space for the set - return how many spaces are reserved for backend Array
     * @return
     */
    int length();

    /**
     * Return the element in the index position if the index is in range
     * @param index
     * @return
     */
    T get(int index);

    /**
     * Union this set with other set and return combined set
     * @param other
     * @return
     */
    SetADT<T> union(SetADT<T> other);

    /**
     * Return set of intersection between this and other set
     * @param other
     * @return
     */
    SetADT<T> intersection (SetADT<T> other);

    /**
     * Return a set of differences between this and other set
     * @param other
     * @return
     */
    SetADT<T> difference (SetADT<T> other);

    /**
     *
     */
    Iterator<T> iterator();
}
