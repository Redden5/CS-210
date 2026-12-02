package week7;

import java.io.File;
import java.util.Scanner;

public class TestDirectoryList {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the directory name: ");
        String dir = in.nextLine();
        File dirFile = new File(dir);
        if (dirFile.exists()) {
            DirectoryList.showDirectoryContent(dirFile, "", "\t");
        }
    }
}
