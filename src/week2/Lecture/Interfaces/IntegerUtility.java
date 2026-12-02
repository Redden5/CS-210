package week2.Lecture.Interfaces;

public interface IntegerUtility {

    /**
     * This method sums two integers
     * @param a
     * @param b
     * @return
     */
    int sum (int a, int b);

    /**
     * This method returns min number from the given two integers
     * @param a
     * @param b
     * @return
     */
    int min (int a, int b);

    /**
     * This method returns max number from the given two integers
     * @param a
     * @param b
     * @return
     */
    int max (int a, int b);

    /**
     * This method shifts parameter a by b amount to the right
     * @param a
     * @param b
     * @return
     */
    int bitWiseShift (int a, int b);

    /**
     * Display the class name for that interface
     */
    default void display() {
        System.out.println("IntegerUtility");
    }
}
