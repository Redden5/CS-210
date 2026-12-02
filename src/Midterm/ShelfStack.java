package Midterm;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Stack;

public class ShelfStack {

    private Stack<Shelf> stack = new Stack<>();

    /**
     * This method gets the size of the sack of shelves
     * @return int size of the stack
     */
    public int size() {
        return stack.size();
    }

    /**
     * This method adds a shelf to the stack
     * @param shelf The shelf being added
     */
    public void addShelf(Shelf shelf) {
        stack.push(shelf);
    }

    /**
     * This method sorts the stack by converting it to an array and using collections sort method
     */
    public void sortShelves() {//O(n^2)
        //Create array
        ArrayList<Shelf> list = new ArrayList<>(stack);

        //USe collections method to sort array and clear the stack
        list.sort(Comparator.comparingInt(Shelf::size));
        stack.clear();

        //Push each method from the list to the stack
        for (int i = 0; i < list.size(); i++) {
            stack.push(list.get(i));
        }

    }

    /**
     * This method prints out each identification string for each stack
     * @return null
     */
    public String toString() {
        //Create temp stack
        Stack<Shelf> tempStack = new Stack<>();

        //Pop each element, print it and add it to the temp stack
        while (!stack.isEmpty()) {
            Shelf tempShelf = stack.pop();
            System.out.println(tempShelf.getIdentifier());
            tempStack.push(tempShelf);
        }

        //Add them from the temp stack back to the original
        while (!tempStack.isEmpty()) {
            stack.push(tempStack.pop());
        }
        return null;
    }
}
