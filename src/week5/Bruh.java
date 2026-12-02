package week5;

public class Bruh {
    public static void main(String[] args) {
        System.out.println(isPalidrome(-121));
    }

    private static boolean isPalidrome(int x) {
        String intString = Integer.toString(x);
        StringBuilder newString = new StringBuilder();
        for (int i = intString.length() - 1; i >= 0; i--) {
            newString.append(intString.charAt(i));
        }
        String newString2 = String.valueOf(newString);
        return newString2.equals(intString);
    }
}
