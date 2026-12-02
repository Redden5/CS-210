package LeetCodes;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        for (int i = 0; i < 100; i++) {
            if ((2 + i^2) % 10 == 0) {
                System.out.println((2+i^2) % 10 + " : " + i);
            }
        }
    }
}
