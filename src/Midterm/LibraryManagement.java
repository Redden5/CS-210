package Midterm;

public class LibraryManagement {
    public static void main(String[] args) {
        //Create books to test classes and methods
        Book book1 = new Book("Book1", "Brandon Redden", "Fiction", 28374, true, true);
        Book book2 = new Book("Book2", "Grayson Maddox", "NonFiction", 84736, true, true);
        Book book3 = new Book("Book3", "Ethan Wood", "Reference", 71093, true, true);
        Book book4 = new Book("Book4", "Elise Pye", "NonFiction", 81104, true, true);
        Book book5 = new Book("Book5", "Nate Kirk III", "Reference", 85028, true, true);

        //Create different shelves and add the corresponding books
        //Fiction shelf
        Shelf fictionShelf = new Shelf();
        fictionShelf.setIdentifier("Fiction");
        fictionShelf.addBook(book1);
        System.out.println("Test that books have been added:");
        System.out.println("Fiction Shelf");
        for (int i = 0; i < fictionShelf.size(); i++) {
            System.out.println(fictionShelf.getBook(i));
            System.out.println();
        }

        //NonFiction shelf
        Shelf nonFictionShelf = new Shelf();
        nonFictionShelf.setIdentifier("NonFiction");
        nonFictionShelf.addBook(book2);
        nonFictionShelf.addBook(book4);
        System.out.println("NonFiction Shelf: ");
        for (int i = 0; i < nonFictionShelf.size(); i++) {
            System.out.println(nonFictionShelf.getBook(i));
            System.out.println();
        }

        //Reference shelf
        Shelf referenceShelf = new Shelf();
        referenceShelf.setIdentifier("Reference");
        referenceShelf.addBook(book3);
        referenceShelf.addBook(book5);
        System.out.println("Reference Shelf: ");
        for (int i = 0; i < referenceShelf.size(); i++) {
            System.out.println(referenceShelf.getBook(i));
            System.out.println();
        }

        //Create shelf stack
        ShelfStack shelves = new ShelfStack();

        //Add shelves to the stack
        shelves.addShelf(fictionShelf);
        shelves.addShelf(nonFictionShelf);
        shelves.addShelf(referenceShelf);


        //Create reservation queue
        BookQueue reservations = new BookQueue();

        //When a book is reserved it is added to the queue and removed from its shelf
        reservations.borrow(book2);
        reservations.borrow(book4);
        nonFictionShelf.removeBook(book4);
        nonFictionShelf.removeBook(book2);
        reservations.borrow(book5);
        referenceShelf.removeBook(book5);

        //Check to see if the shelf contains the books that were checked out
        System.out.println("Test that book have been removed from shelves after reservation:");
        System.out.println("NonFiction shelf: ");
        for (int i = 0; i < nonFictionShelf.size(); i++) {
            System.out.println(nonFictionShelf.getBook(i));
            System.out.println();
        }
        System.out.println("Reference shelf: ");
        for (int i = 0; i < referenceShelf.size(); i++) {
            System.out.println(referenceShelf.getBook(i));
            System.out.println();
        }


        System.out.println("Test that books have been added to reserved " +
                "and that their availability has been changed:");
        reservations.toString();

        System.out.println();
        reservations.reverseQueue();

        System.out.println("Test that reservations have been reversed: ");
        reservations.toString();

        //Check the order of the shelves then sort them
        System.out.println("Unsorted shelves: ");
        shelves.toString();

        System.out.println();
        shelves.sortShelves();

        System.out.println("Sorted Shelves: ");
        shelves.toString();

        //Now return the books and check their condition
        reservations.returnBook(book2);
        nonFictionShelf.addBook(book2);
        reservations.returnBook(book4);
        nonFictionShelf.addBook(book4);
        reservations.returnBook((book5));
        referenceShelf.addBook(book5);

        //Check Fiction books
        System.out.println("Fiction Shelf");
        for (int i = 0; i < fictionShelf.size(); i++) {
            System.out.println(fictionShelf.getBook(i));
            System.out.println();
        }

        //Check NonFiction Shelf
        System.out.println("NonFiction Shelf: ");
        for (int i = 0; i < nonFictionShelf.size(); i++) {
            System.out.println(nonFictionShelf.getBook(i));
            System.out.println();
        }

        //Check Reference shelf
        System.out.println("Reference Shelf: ");
        for (int i = 0; i < referenceShelf.size(); i++) {
            System.out.println(referenceShelf.getBook(i));
            System.out.println();
        }
    }
}
