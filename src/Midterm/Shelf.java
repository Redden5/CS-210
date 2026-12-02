package Midterm;

import java.util.ArrayList;

public class Shelf {

    private String identifier;
    private ArrayList<Book> bookList = new ArrayList<>();

    //Get the size of the list
    public int size() {
        return bookList.size();
    }

    public void setIdentifier(String string) {
        this.identifier = string;
    }

    public String getIdentifier() {
        return identifier;
    }

    //Add a book to the list
    public void addBook (Book book) {
        bookList.add(book);
    }

    //Remove a certain book from the list
    public void removeBook (Book book) {
        bookList.remove(book);
    }

    //Get a book from a certain index
    public Book getBook(int index) {
        return bookList.get(index);
    }

    //Check if the list is empty
    public boolean isEmpty() {
        return bookList.isEmpty();
    }
}
