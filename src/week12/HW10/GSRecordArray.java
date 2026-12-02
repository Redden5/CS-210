package week12.HW10;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeParseException;

public class GSRecordArray implements GSRecordArrayADT {



    //Initial size for default constructor
    final static int size = 10;
    //Initial count for number of records
    private int count = 0;

    //The array of GSRecords
    private GSRecord[] data;

    //Default constructor
    public GSRecordArray() {
        data = new GSRecord[size];
    }

    //Custom constructor
    public GSRecordArray(int initialSize) {
        data = new GSRecord[initialSize];
    }

    //Getters and setters
    public int getCount() {
        return count;
    }
    public int getLength() {
        return data.length;
    }
    public GSRecord getRecord(int i) {
        return data[i];
    }

    public void addRecord (GSRecord record) {
        if (count == data.length) doubleGSRecords();
        data[count] = record;
        count++;
    }

    public boolean isSameGame(GSRecord record1, GSRecord record2) {
        //Compare the games based on the title and console
        try {
            return record1.getData()[1].equalsIgnoreCase(record2.getData()[1])
                    && record1.getData()[2].equalsIgnoreCase(record2.getData()[2]);
        } catch (NullPointerException e) {
            return false;
        }
    }

    public boolean isValidNumbers(GSRecord record) {
        //Get the data from the record
        String[] fields = record.getData();
        //Check for negative numbers in the whole record
        for (String field : fields) {
            try {
                if (Double.parseDouble(field) < 0) return false;
            } catch (NumberFormatException e) {
                continue;
            }
        }
        return true;
    }

    public boolean isValidDates(GSRecord record) {
        //Get the data from the record
        String [] fields = record.getData();
        //Check to make sure that the release date is before the latest update
        try {
            //Convert the dates to ChronoLocalDates so that they can be compared
            ChronoLocalDate releaseDate = LocalDate.parse(fields[fields.length - 2]);
            ChronoLocalDate lastUpdate = LocalDate.parse(fields[fields.length - 1]);
            //Make sure the dates are valid
            if (lastUpdate.isBefore(releaseDate)) return false;
        } catch (DateTimeParseException e) {
            return true;
        }
        return true;
    }

    public boolean checkForUnknown (GSRecord record) {
        //Get the data of the record
        String [] fields = record.getData();
        //Check for unknown values
        for (String field : fields) {
            if (field.equals("?") || field.equals("Unknown")) return false;
        }
        return true;
    }

    public boolean saleVerification(GSRecord record) {
        //Make sure the record has the sale values
        if (record.getData().length < 12) return false;
        try {
            //Get all of the sale values
            double total_sales = Double.parseDouble(record.getData()[7]);
            double na_sales = Double.parseDouble(record.getData()[8]);
            double jp_sales = Double.parseDouble(record.getData()[9]);
            double pal_sales = Double.parseDouble(record.getData()[10]);
            double other_sales = Double.parseDouble(record.getData()[11]);
            double all_sales = na_sales + jp_sales + pal_sales + other_sales;
            //Compare the sale values
            if (total_sales == all_sales) return true;
        } catch (NumberFormatException e) {
            return false;
        }
        return false;
    }

    public void doubleGSRecords () {
        //Create new Array size and check for memory error
        int newSize = data.length * 2;
        if (newSize <= data.length) throw new OutOfMemoryError();
        //Create new Array and copy the data over
        GSRecordArray newRecords = new GSRecordArray(newSize);
        for (int i = 0; i < data.length; i++) {
            newRecords.data[i] = data[i];
        }
        //Reassign the reference
        data = newRecords.data;
        return;
    }
}
