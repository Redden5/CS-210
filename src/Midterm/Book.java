package Midterm;

public class Book {

    //Variables to creat book object
    private String title;
    private String author;
    private String genre;
    private int ISBN;
    private boolean availability;
    private boolean condition;

    //Beginning of getter and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getISBN() {
        return ISBN;
    }

    public void setISBN(int ISBN) {
        this.ISBN = ISBN;
    }

    public boolean getAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    public Boolean getCondition() {
        return condition;
    }

    public void setCondition(boolean condition) {
        this.condition = condition;
    }
    //End of getters and setters

    //Default constructor
    public Book() {

    }

    //Custom constructor
    public Book (String title, String author, String genre,
                 int ISBN, boolean availability, boolean condition) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.ISBN = ISBN;
        this.availability = availability;
        this. condition = condition;
    }

    //Copy constructor
    public Book (Book book) {
        this.title = book.getTitle();
        this.author = book.getAuthor();
        this.genre = book.getGenre();
        this.ISBN = book.getISBN();
        this.availability = book.getAvailability();
        this.condition = book.getCondition();
    }

    /**
     * This method changes the availability of a book when it is checked out
     */
    public void checkOut () {
        setAvailability(false);
    }

    /**
     * This method changes the availability of a book when it is turned in
     */
    public void returnBook() {
        setAvailability(true);
    }

    /**
     * Converts the book to a printable format
     * @return null
     */
    @Override
    public String toString() {
        String conditionString;
        if (condition) {
            conditionString = "Good";
        } else {
            conditionString = "False";
        }
        return("Title: " + title + "\nAvailability: " + availability + "\nCondition: " + conditionString);
    }
}
