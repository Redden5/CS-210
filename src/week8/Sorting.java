package week8;

import java.util.Arrays;
import java.util.Random;

public class Sorting {
    public static void main(String[] args) {
        int n = 10;
        Integer[] array = new Integer[n];
        Integer[] array2 = new Integer[n];

        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            array[i] = rand.nextInt(100);
        }
        System.out.println(Arrays.toString(array));

        for (int i = 0; i < n; i++) {
            array2[i] = rand.nextInt(100);
        }
        System.out.println(Arrays.toString(array2));

        long startTime = System.currentTimeMillis();
        selectionSort(array);
        insertionSort(array2);
        Arrays.sort(array);
        long endTime = System.currentTimeMillis();
        System.out.println("Time taken: " + (endTime - startTime) + "ms");
        System.out.println(Arrays.toString(array));
        System.out.println(Arrays.toString(array2));
    }

    private static void insertionSort(Comparable ...array) {
        if (array == null || array.length < 2) return;
        int n = array.length;
        for (int i = 1; i < n; i++) {
            Comparable temp = array[i];
            int j = i - 1;
            for (; j >= 0 && temp.compareTo(array[j]) < 0; j--) {
                array[j + 1] = array[j];
            }
        }

    }

    private static void selectionSort(Comparable  ...array) {
        if (array == null || array.length < 2) {
            return;
        }
        int n = array.length;
        for (int i = n-1; i >= 0; i--) {
            int iMax = i;
            for (int j = i-1; j >= 0; j--) {
                if (array[j].compareTo(array[iMax]) > 0 ){
                    iMax = j;
                }
            }
            if (iMax != i) {
                Comparable temp = array[i];
                array[i] = array[iMax];
                array[iMax] = temp;
            }
        }
    }
}
