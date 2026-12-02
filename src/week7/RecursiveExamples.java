package week7;

public class RecursiveExamples {
    static int fibArray [];
    public static void main(String[] args) {

        int n = 1000;
        //System.out.println(recursiveSum(n));
        //System.out.println(iterativeSum(n));
        //System.out.println(recursiveFactorial(n));
        //System.out.println(iterativeFactorial(n));

        fibArray = new int[n + 1];
        fibArray[0] = 0;
        fibArray[1] = 1;
        fibArray[2] = 1;
        System.out.println(iterativeFibonacci(n));
        System.out.println(recursiveFibMemoization(n));
        //System.out.println(recursiveFibonacci(n));
    }

    private static int recursiveFibMemoization(int n) {
        if (n <= 0) throw new IllegalArgumentException();
        if (fibArray[n] != 0) return fibArray[n];
        fibArray[n] = recursiveFibMemoization(n - 1) + recursiveFibMemoization(n - 2);
        return fibArray[n];
    }

    private static int recursiveFibonacci(int n) {
        if (n <= 0) throw new IllegalArgumentException();
        if (n == 1 || n == 2) return 1;
        return recursiveFibonacci(n - 1) + recursiveFibonacci(n - 2);
    }

    private static int iterativeFibonacci(int n) {
        if (n <= 0) throw new IllegalArgumentException();
        if (n == 1 || n == 2) return 1;
        int fib = 0;
        int prev = 1;
        int current = 1;
        for (int i = 3; i <= n; i++) {
            fib = prev + current;
            prev = current;
            current = fib;
        }

        return fib;
    }

    private static long iterativeFactorial(int n) {
        if ( n ==0) return 1;
        if (n < 0) throw new IllegalArgumentException();
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    private static long recursiveFactorial(int n) {
        if (n == 0) return 1;
        if (n < 0) throw new IllegalArgumentException();
        return recursiveFactorial(n - 1) * n;
    }

    private static int iterativeSum(int n) {
        if (n == 0) return 0;
        if (n < 0) throw new IllegalArgumentException();
        int sum = 0;
        for (int i = 0; i <= n; i++) {
            sum = sum + i;
        }
        return sum;
    }

    private static int recursiveSum(int n) {
        if (n == 0) return 0;
        if (n < 0) throw new IllegalArgumentException();
        return recursiveSum(n - 1) + n;

    }
}
