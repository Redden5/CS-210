package week3;

import java.util.ArrayList;
import java.util.Iterator;

public class Notes {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < 16; i++) {
            list.add(i);
        }
        System.out.println(list.size());
        System.out.println(list.set(5, 10));

        /*
        Big O notation: represents the amount of time a program will take to run.
        T(n) = n^2 + 5n + 29
        = O(n^2) <- the highest value at n represents the time, disregard the rest of the polynomial.

        T(n) = 5n^3 + 4n + 25
        O(n^3) ignoring the constant in front of n.
         */

        /*
        Linked List
        * Has to access each element sequentially when finding an index = not good for random access.
        * "Head" = First element of list. "Tail" = last element of list.
         */

        /*
        ArrayList:
        Dis - Cannot use all memory.
        -add/remove takes a lot of time.

        LinkedList:
        Made up of nodes, each node contains Data/Link
        Single LinkedList - SLL: Must start from the first node and can only go in one direction.
        Double LinkedList - DLL: Can travel forwards and backwards between nodes.
        Circular LinkedList - CLL: can be single or double linked list, instead of the tail pointing to null,
        it points back to the head, and vice versa if it is a double linked list.
         */
    }
}
