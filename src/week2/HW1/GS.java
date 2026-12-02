package week2.HW1;

/**
 * @Author Brandon Redden
 * 9/05/2024
 * Reads the GS file and identifies invalid and duplicates, and adds the valid game to an Array
 * and then displays the array with headers in the output.
 */

import java.io.*;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class GS {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter filepath to read: ");
        String fileName = scanner.nextLine();
        int duplicateCounter = 0;
        int invalidCounter = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String header = br.readLine();
            String[] headers = header.split(",");
            int numColumns = headers.length;

            //Initialize arrays for storing unique games
            String[][] uniqueGames = new String[64018][numColumns];
            int uniqueGameCount = 0;

            String line;
            int currentLineNumber = 0;

            //Read each line from the file
            while ((line = br.readLine()) != null) {
                currentLineNumber++;
                String[] fields = line.split(",");

                //Check for duplicates
                boolean isDuplicate = false;
                for (int i = 0; i <= uniqueGameCount; i++) {
                    if (isSameGame(uniqueGames[i], fields)) {
                        duplicateCounter++;
                        System.out.println("Duplicate at line: " + currentLineNumber);
                        isDuplicate = true;
                        break;
                    }
                }
                if (isDuplicate) {
                    continue;
                }

                //Check for valid data
                if (!isValidNumbers(fields) || !isValidDates(fields) || !checkForUnknown(fields)) {
                    System.out.println("Invalid data at line " + currentLineNumber);
                    invalidCounter++;
                    continue;
                }

                //Add unique game
                uniqueGames[uniqueGameCount++] = fields;
            }

            //Print our header line with semicolons
            System.out.println(String.join(";", headers));

            //Print unique games with semicolons
            System.out.println("Number of duplicates: " + duplicateCounter);
            System.out.println("Number of invalid games: " + invalidCounter);
            System.out.println("Number of unique games: " + uniqueGameCount);
            for (int i = 0; i < uniqueGameCount; i++) {
                System.out.println(String.join(";", uniqueGames[i]));
            }
        } catch (FileNotFoundException e) {
            System.out.println("File cannot be found.");
        } catch (IOException e) {
            System.out.println("File cannot be read.");
        }
    }

    /**
     * This method compares the games based on their title and console.
     * @param game1 First game being compared.
     * @param game2 Second game being compared.
     * @return True if they are the same, false if not.
     */
    private static boolean isSameGame(String[] game1, String[] game2) {
        //Compare the games based on the title and console
        try {
            return game1[1].equalsIgnoreCase(game2[1]) && game1[2].equalsIgnoreCase(game2[2]);
        } catch (NullPointerException e) {
            return false;
        }

    }

    /**
     * This method checks to see if the numbers about the game is valid.
     * @param fields Game being examined.
     * @return True if the data is valid, false if not.
     */
    private static boolean isValidNumbers(String[] fields) {
        //Check for negative numbers
        for (String field : fields) {
            try {
                if (Double.parseDouble(field) < 0) return false;
            } catch (NumberFormatException e) {
                continue;
            }
        }
        return true;
    }

    /**
     * Checks to see if the dates are valid
     * @param fields Game being checked
     * @return True if they are valid, false if not.
     */
    private static boolean isValidDates(String[] fields) {
        try {
            ChronoLocalDate releaseDate = LocalDate.parse(fields[fields.length - 2]);
            ChronoLocalDate lastUpdate = LocalDate.parse(fields[fields.length - 1]);
            if (lastUpdate.isBefore(releaseDate)) return false;
        } catch (DateTimeParseException e) {
            return true;
        }
        return true;
    }

    /**
     * Checks for unknown values in the game data
     * @param fields The game being checked
     * @return True if they are valid, false if not
     */
    private static boolean checkForUnknown (String[] fields) {
        //Check for unknown values
        for (String field : fields) {
            if (field.equals("?") || field.equals("Unknown")) return false;
        }
        return true;
    }
}