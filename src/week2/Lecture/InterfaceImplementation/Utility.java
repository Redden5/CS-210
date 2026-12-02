package week2.Lecture.InterfaceImplementation;

import week2.Lecture.Interfaces.IntegerUtility;
import week2.Lecture.Interfaces.StringUtility;

public class Utility implements IntegerUtility, StringUtility {
    /**
     * This method sums two integers
     *
     * @param a
     * @param b
     * @return
     */
    @Override
    public int sum(int a, int b) {
        return a + b;
    }

    /**
     * This method returns min number from the given two integers
     *
     * @param a
     * @param b
     * @return
     */
    @Override
    public int min(int a, int b) {
        return Math.min(a, b);
    }

    /**
     * This method returns max number from the given two integers
     *
     * @param a
     * @param b
     * @return
     */
    @Override
    public int max(int a, int b) {
        return Math.max(a, b);
    }

    /**
     * This method shifts parameter a by b amount to the right
     *
     * @param a
     * @param b
     * @return
     */
    @Override
    public int bitWiseShift(int a, int b) {
        return a >> b;
    }

    /**
     * Display the class name for that interface
     */
    @Override
    public void display() {
        System.out.println("Utility");
    }

    /**
     * This method returns the count of how many char c are in String str
     * @param c
     * @param str
     * @return
     */
    @Override
    public int getFrequency(char c, String str) {
        if (str == null || str.length() == 0) return 0;
        int total = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == c) {
                total++;
            }
        }

        return 0;
    }

    /**
     * This method returns the count of how many char c are in String str based on the case sensitivity condition
     * @param c
     * @param str
     * @param type
     * @return
     */
    public int getFrequency(char c, String str, boolean type) {
        if (str == null || str.length() == 0) return 0;
        if (type) return getFrequency(c, str);
        char charC = (c + "").toUpperCase().charAt(0);
        String str2 = str.toUpperCase();
        return getFrequency(charC, str2);
    }

    /**
     * This method returns the combined string of str1 and str2
     *
     * @param str1
     * @param str2
     * @return
     */
    @Override
    public String concat(String str1, String str2) {
        if (str1 != null && str2 != null) return str1 + str2;
        else if (str1 == null && str2 == null) return "";
        else if (str1 == null) return str2;
        else return str1;
    }
}
