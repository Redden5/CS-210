package week2.Lecture.Interfaces;

public interface StringUtility {

    /**
     * This method returns the count of how many char c are in String str
     * @param c
     * @param str
     * @return
     */
    int getFrequency(char c, String str);

    /**
     * This method returns the combined string of str1 and str2
     * @param str1
     * @param str2
     * @return
     */
    String concat (String str1, String str2);

    /**
     * Display the class name for that interface
     */
    default void display() {
        System.out.println("StringUtility");
    }
}
