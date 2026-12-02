/**
 * @Author Brandon Redden
 * 9/14/2024
 * Reads the GS file and identifies invalid and duplicates, give each unique game a unique ID number
 * and adds the valid game to an Array and then displays the array with headers in the output.
 */
package week4.HW3;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.Scanner;

public class GS2 {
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

            //Initialize arrays for storing unique games and their ID Numbers
            String[][] data = new String[10][numColumns];
            int recordCount = 0;
            String line;
            int currentLineNumber = 0;
            int idNumber = 1;
            boolean saleVerification = false;

            //Read each line from the file
            while ((line = br.readLine()) != null) {
                currentLineNumber++;
                String[] fields = line.split(",");

                //Check for duplicates
                boolean isDuplicate = false;
                for (int i = 0; i <= recordCount; i++) {
                    if (isSameGame(data[i], fields)) {
                        System.out.println("Duplicate at line: " + currentLineNumber + " " + "Data: " + Arrays.toString(fields));
                        duplicateCounter++;
                        isDuplicate = true;
                        break;
                    }
                }
                if (isDuplicate) {
                    continue;
                }

                //Check for valid data
                if (!isValidNumbers(fields) || !isValidDates(fields) || !checkForUnknown(fields)) {
                    System.out.println("Invalid data at line: " + currentLineNumber + " Data: " + Arrays.toString(fields));
                    invalidCounter++;
                    continue;
                }

                //Check for sale verification
                if (fields.length < 12) {
                    saleVerification = false;
                } else {
                    try {
                        double total_sales = Double.parseDouble(fields[7]);
                        double na_sales = Double.parseDouble(fields[8]);
                        double jp_sales = Double.parseDouble(fields[9]);
                        double pal_sales = Double.parseDouble(fields[10]);
                        double other_sales = Double.parseDouble(fields[11]);
                        double all_sales = na_sales + jp_sales + pal_sales + other_sales;
                        if (total_sales == all_sales) saleVerification = true;
                    } catch (NumberFormatException e) {
                        saleVerification = false;
                    }
                }

                //Check for Array size
                recordCount++;
                if (recordCount == data.length) {
                    data = doubleUniqueGames(data);
                }
                //Increase the size of the data and re-organize to make room for the idNumber and sale verification
                fields = Arrays.copyOf(fields, fields.length + 2);
                for (int i = fields.length - 2; i > 0; i--) {
                    fields[i] = fields[i - 1];
                }
                //Add in the id number and sale verification
                fields[0] = String.valueOf(idNumber);
                idNumber++;
                fields[fields.length - 1] = Boolean.toString(saleVerification);
                //Add the game to data
                data[recordCount] = fields;
            }

            //Space
            System.out.println();

            //Display the data for invalid, valid, duplicates, and the number of lines read
            System.out.println("Number of lines read: " + currentLineNumber);
            System.out.println("Number of games in memory: " + recordCount);
            System.out.println("Number of invalid games: " + invalidCounter);
            System.out.println("Number of duplicate games: " + duplicateCounter);

            //Space
            System.out.println();

            //Add the new columns to the header the same way we added the data to fields
            headers = Arrays.copyOf(headers, headers.length + 2);
            for (int i = headers.length - 2; i > 0; i--) {
                headers[i] = headers[i - 1];
            }
            headers[0] = "ID Number";
            headers[headers.length - 1] = "Sale Verification";

            //Convert the data arrays to strings and display
            String dataDisplay;
            for (int i = recordCount; i > 0; i--) {
                dataDisplay = String.join(";", data[i]);
                System.out.println("Data: " + dataDisplay);
            }
            String headersDisplay = String.join(";", headers);
            System.out.println("Columns: " + headersDisplay);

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
        //Check to make sure that the release date is before the latest update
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

    /**
     * Doubles the size of the Array and copies the old data into a new Array
     * @param currentGames The old Array
     * @return The new Array
     */
    private static String[][] doubleUniqueGames (String[][] currentGames) {
        //Create new Array size and check for memory error
        int newSize = currentGames.length * 2;
        if (newSize <= currentGames.length) throw new OutOfMemoryError();
        //Create new Array and copy the data over
        String[][] newGames = new String[newSize][];
        for (int i = 0; i < currentGames.length; i++) {
            newGames[i] = currentGames[i];
        }
        //Reassign the reference
        currentGames = newGames;
        return currentGames;
    }
}

