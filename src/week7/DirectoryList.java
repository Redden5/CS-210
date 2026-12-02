package week7;

import java.io.File;

public class DirectoryList {

    public static void showDirectoryContent(File file, String prev, String tab) {
        System.out.print(file.getName() + " [ ");
        System.out.print(file.getAbsolutePath() + " ");
        if (file.isDirectory()) {
            System.out.print(" D ");
        }
        if (file.isFile()) {
            System.out.print(" F ");
        }

        if (file.isHidden()) {
            System.out.print(" H ");
        }
        if (file.canRead()) {
            System.out.print(" R ");
        }
        if (file.canWrite()) {
            System.out.print(" W ");
        }
        if (file.canExecute()) {
            System.out.print(" E ");
        }
        if (file.isDirectory()) {
            System.out.println(getTotalLength(file) + " ] ");
        } else {
            System.out.println(file.length() + " ] ");
        }
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            for (File aFile : files) {
                showDirectoryContent(aFile, prev + tab, tab);
            }
        }
    }

    private static long getTotalLength(File file) {
        long totalSize = 0;
        if (file.isFile()) return file.length();
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            for (File aFile : files) {
                totalSize += getTotalLength(aFile);
            }
        }
        return totalSize;
    }
}
