package Midterm;

import java.util.*;

public class BookQueue {

    private ArrayDeque<Book> bookQueue = new ArrayDeque<>();

    //Check if queue is empty
    public boolean isEmpty() {
        return bookQueue.isEmpty();
    }

    //Book is borrowed from the library adding it to the queue
    public void borrow(Book book) {
        bookQueue.add(book);
        book.checkOut();
    }

    //Book is returned to the library removing it from the queue and changing the condition
    public void returnBook (Book book) {
        bookQueue.remove(book);
        book.returnBook();
        book.setCondition(false);
    }

    /**
     * This method reverses the order of the queue by converting it to an array and sorting
     * then pushing all of the elements back to the queue
     */
    public void reverseQueue() {//O(n^2)
        //Remove the books from the queue and add them to the stack to reverse their order
        List<Book> temp = new ArrayList<>(bookQueue);
        bookQueue.clear();

        //Add the book back into the queue
        for (int i = temp.size() - 1; i >= 0; i--) {
            bookQueue.add(temp.get(i));
        }
    }

    /**
     * This method prints the books in the list in a readable manner
     * @return null
     */
    public String toString() {
        Iterator<Book> iterator = bookQueue.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        return null;
    }
}
