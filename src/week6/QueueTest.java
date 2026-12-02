package week6;

import java.util.*;

public class QueueTest {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        ArrayDeque<Integer> aq = new ArrayDeque<>();
        q.add(1); aq.add(1);
        q.add(2); aq.addFirst(4);
        q.add(3); aq.addLast(10);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q.add(9);
        q.add(10);
        System.out.println(q);
        while (!q.isEmpty()) {
            System.out.print(q.remove() + ", ");
        }
        System.out.println(q);
    }
}
