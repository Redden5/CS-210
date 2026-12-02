package week11.HW9;

import week12.HW10.GSRecord;
import week12.HW10.MUArray;
import week12.HW10.MUHashTable;
import week12.HW10.MULinkedList;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class GS3_0 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter filepath to read: ");
        String fileName = scanner.nextLine();
        int duplicateCounter = 0;
        int invalidCounter = 0;
        int currentLineNumber = 0;
        String [] headers = new String[14];
        MUArray<Object> data = new MUArray<>(Object.class);
        MULinkedList<Object> MULinkedList = new MULinkedList<>();

        try {
            System.out.println("Processing data...");
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String header = br.readLine();
            headers = header.split(",");
            String line;

            //Read each line from the file
            while ((line = br.readLine()) != null) {
                currentLineNumber++;
                GSRecord record = new GSRecord(0, null, false);
                record.setData(line.split(","));

                //Check for duplicates
                for (int i = 0; i <= data.getLength() - 1; i++) {
                    if (data.isSameGame(record, (GSRecord) data.getData(i))) {
                        duplicateCounter++;
                        break;
                    }
                }

                //Check that the record data is valid
                if (!data.isValidNumbers(record) || !data.isValidDates(record) || !data.checkForUnknown(record)) {
                    invalidCounter++;
                    continue;
                }

                //Check for the sale verification
                record.setSaleVerify(data.saleVerification(record));
                //Add the idNumber to the record
                record.setIdNumber(data.getCount());

                //Add data to array
                data.addAt(record, 0);
                MULinkedList.add(record);
            }
            System.out.println("Processing complete!");
        } catch (IOException e) {
            System.out.println("Invalid file");
        }

        System.out.println();

        //Get the input of what data loop the user wants to use
        int output;

        output = userLoop();

        //While loop runs as long as user does not choose 'quit'
        while (output != 9) {
            //Each case runs the different options of the data loops
            switch (output) {

                //Sort the data based on the parameter that the user inputs
                case 1:
                    System.out.println("Enter file name to write to or hit enter to print to console: ");
                    fileName = scanner.nextLine();
                    data.output(fileName);
                    System.out.println("Columns: " + Arrays.toString(headers));
                    System.out.println("Total lines read: " + currentLineNumber);
                    System.out.println("Total duplicate games: " + duplicateCounter);
                    System.out.println("Total invalid games " + invalidCounter);

                    System.out.println();
                    break;

                    //Find data based on the parameter that the user inputs
                    case 2:
                        System.out.println("Enter column to search: ");
                        try {
                            int findColumn = Integer.parseInt(scanner.nextLine());
                            System.out.println("Enter EXACT text to search for: ");
                            String findAttribute = scanner.nextLine();
                            data.find(findAttribute, findColumn);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input.");
                        }

                        System.out.println();
                        break;

                    //Find the performance of the top 5 games in the given year
                    case 3:
                        System.out.println("Enter 'release_date' year to find performance: YYYY-MM-DD");
                        String performanceYear = scanner.nextLine();
                        data.performance(performanceYear);

                        System.out.println();
                        break;

                    //Sort the data based on the parameter that the user inputs
                    case 4:
                        //Get the column the user wants to sort by
                        System.out.println("Enter column number to sort by: ");
                        try {
                            //Get the column that the user wants to use as sort parameter
                            int sortColumn = Integer.parseInt(scanner.nextLine());
                            //Sort array
                            System.out.println("Sorting...");
                            data.sort(sortColumn);
                            System.out.println("Sorting complete!");

                            System.out.println();
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input.");
                        }

                        System.out.println();
                        break;

                    case 5:
                        System.out.println("Enter file name to merge into existing data: ");
                        fileName = scanner.nextLine();

                        //Try to read through the given file
                        try {
                            BufferedReader br = new BufferedReader(new FileReader(fileName));
                            String line;
                            while ((line = br.readLine()) != null) {
                                currentLineNumber++;
                                //Convert each line to a GSRecord so it can be verified before adding
                                GSRecord record = new GSRecord(0, null, false);
                                record.setData(line.split(","));

                                //Check for duplicates
                                if (MULinkedList.contains(record)) continue;

                                //Check that the record data is valid
                                if (!data.isValidNumbers(record) || !data.isValidDates(record) || !data.checkForUnknown(record)) {
                                    invalidCounter++;
                                    continue;
                                }

                                //Check for the sale verification
                                record.setSaleVerify(data.saleVerification(record));
                                //Add the idNumber to the record
                                record.setIdNumber(data.getCount());

                                //Merge data into Ordered Linked List
                                MULinkedList.add(record);
                                data = MULinkedList.convertToArray(data.getCount());
                            }
                        } catch (IOException e) {
                            System.out.println("Invalid file");
                            break;
                        }

                    case 6:
                        System.out.println("Enter file path to purge from existing data: ");
                        fileName = scanner.nextLine();

                        //Try to read through the given file
                        try {
                            BufferedReader br = new BufferedReader(new FileReader(fileName));
                            String line;
                            while ((line = br.readLine()) != null) {
                                //Convert the data to GSRecord so that it can be checked and removed
                                GSRecord record = new GSRecord(0, null, false);
                                record.setData(line.split(","));
                                MULinkedList.remove(record);
                            }
                        } catch (IOException e) {
                            System.out.println("Invalid file");
                            break;
                        }
                        data = MULinkedList.convertToArray(data.getCount());
                        break;

                    case 7:
                        System.out.println("Enter file path to print Linked List: ");
                        fileName = scanner.nextLine();

                        MULinkedList.writeToFile(fileName);
                        break;

                    case 8:
                        //Create new HashTable to add data to
                        MUHashTable hashTable = new MUHashTable(data.getCount(), 0.9, 0.4);

                        //Iterate through the MUArray and add each item to the hashTable
                        for (int i = 0; i < data.getCount() - 1; i++) {
                            //Cast each item to a GSRecord so that we can use the title and console to create the hashCode
                            GSRecord temp = (GSRecord) data.getData(i);
                            int hashCode = Math.abs((temp.getData()[1] + " " + temp.getData()[2]).hashCode());
                            System.out.println(hashCode);
                            hashTable.add(temp, hashCode);
                        }
                        fileName = null;
                        hashTable.output(fileName);


            }
                output = userLoop();
        }

        System.out.println("Thank you for using GS 2.0!");
    }

    public static int userLoop() {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Output options: ");
            System.out.println("1. Output");
            System.out.println("2. Find");
            System.out.println("3. Performance");
            System.out.println("4. Sort");
            System.out.println("5. Merge");
            System.out.println("6. Purge");
            System.out.println("7. Records");
            System.out.println("8. HashTable");
            System.out.println("9. Quit");
            System.out.println("Enter choice: ");
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
            return 10;
        }
    }
}
