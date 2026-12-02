package week7;

public class Notes {
    public static void main(String[] args) {
        System.out.println(1/2);
    }

    /*
    LIFO-
        Stack- extension of Vector which is thread safe but not efficient

        Both of these are combined to create ArrayDequeue()

    FIFO-
        Queue- extension of LinkedList, which is efficient for modification

    Recursion- Method that calls itself
        - Has a basic case and a recursive case
        EXAMPLE:
            int sum (int n) {
                if (n == 0) return 0;
                return n + sum(n - 1);
            }

            int factorial (int n) {
                if (n == 1 || n == 0) return 1;
                return n * factorial(n - 1);
            }
     */

}
