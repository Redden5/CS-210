package week6.HW5;

import week12.HW10.GSRecord;
import week12.HW10.GSRecordArray;

import java.io.*;
import java.util.Scanner;

public class GS3 {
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

            //Initialize arrays for storing unique games and their ID Numbers
            GSRecordArray data = new GSRecordArray();
            String line;
            int currentLineNumber = 0;

            //Read each line from the file
            while ((line = br.readLine()) != null) {
                currentLineNumber++;
                GSRecord record = new GSRecord(0, null,false);
                record.setData(line.split(","));

                //Check for duplicates
                for (int i = 0; i <= data.getLength() - 1; i++) {
                    if (data.isSameGame(record, data.getRecord(i))) {
                        System.out.println("Duplicate at line: " + currentLineNumber);
                        duplicateCounter++;
                        break;
                    }
                }

                //Check that the record data is valid
                if (!data.isValidNumbers(record) || !data.isValidDates(record) || !data.checkForUnknown(record)) {
                    System.out.println("Invalid data at line: " + currentLineNumber);
                    invalidCounter++;
                    continue;
                }

                //Check for the sale verification
                record.setSaleVerify(data.saleVerification(record));
                //Add the idNumber to the record
                record.setIdNumber(data.getCount());

                //Add the record to the GSRecordArray
                data.addRecord(record);
            }

            //Print out records in reverse order
            for (int i = data.getCount() - 1; i > 0; i--) {
                System.out.println(data.getRecord(i).toString());
            }

            //Print out headers
            String headersDisplay = String.join(";", headers);
            System.out.println("Headers: " + headersDisplay);

            //Line
            System.out.println();

            //Print out the summary
            System.out.println("Total number of invalid games: " + invalidCounter);
            System.out.println("Total number of duplicate games: " + duplicateCounter);
            System.out.println("Total number of valid games: " + data.getCount());

        } catch (IOException e) {
            System.out.println("Invalid File.");
        }
    }
}
