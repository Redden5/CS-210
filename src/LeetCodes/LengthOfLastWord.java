package LeetCodes;

public class LengthOfLastWord {
    public static void main(String[] args) {
        String input = "Hello World";
        System.out.println(length(input));
    }

    private static int length(String input) {
        String[] words = input.split(" ");
        return words[words.length - 1].length();

    }
}
