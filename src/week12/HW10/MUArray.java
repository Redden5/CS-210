package week12.HW10;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Array;

public class MUArray<T> extends GSRecordArray implements MUArrayADT<T> {

    //Initial size for default constructor
    final static int size = 10;
    //Initial count for number of records
    private int count = 0;

    public int getCount() {
        return count;
    }

    //Generic array being used to store data
    private T[] data;

    //Getter for any element in the array
    public Object getData(int i){
        return data[i];
    }

    //Default constructor
    public MUArray (Class<T> tClass) {
        data = (T[]) Array.newInstance(tClass, size);
    }

    //Custom constructor
    public MUArray (Class<T> tClass, int size) {
        data = (T[]) Array.newInstance(tClass, size);
    }


    @Override
    public void addAt(Object record, int index) {
        //Check to make sure index is inside of array
        if (index < 0 || index > data.length) throw new ArrayIndexOutOfBoundsException();
        //Double array if needed
        if (count == data.length) doubleMUArray();
        //If the index is not in the count then add it
        if (index >= count) {
            data[count] = (T) record;
            count++;
            return;
        }
        //Shift elements over and create room for the new object
        for (int i = count; i > index; i--) {
            data[i] = data[i - 1];
        }
        //Add the new object
        data[index] = (T) record;
        count++;
    }

    @Override
    public void replaceAt(Object record, int index) {
        //Check that the index is within the array
        if (index < 0 || index > data.length) throw new ArrayIndexOutOfBoundsException();
        //Replace object at the given index
        data[index] = (T) record;
    }

    @Override
    public void removeAt(int index) {
        //Check that the index is within the array
        if (index < 0 || index > data.length) throw new ArrayIndexOutOfBoundsException();
        //Shift all of the values to the left, replacing the one at the given index
        for (int i = index; i < data.length; i++) {
            data[i] = data[i + 1];
        }
    }

    @Override
    public void remove(Object record) {
        //Iterate through the number of objects
        for (int i = 0; i < count; i++) {
            //If they are equal to the one being removed iterate through the rest
            if (getData(i).equals(record)) {
                //Shift all elements to the left replacing the one that needs to be removed
                for (int j = i; j < count; j++) {
                    data[j] = data[j + 1];
                }
            }
        }
    }

    public void doubleMUArray() {
        //Create new Array size and check for memory error
        int newSize = data.length * 2;
        if (newSize <= data.length) throw new OutOfMemoryError();
        //Create new Array and copy the data over
        MUArray newData = new MUArray(Object.class, newSize);
        for (int i = 0; i < data.length; i++) {
            newData.data[i] = data[i];
        }
        //Reassign the reference
        data = (T[]) newData.data;
        return;
    }

    /**
     * This method either write the data to the given file or prints it to the console
     * @param fileName The file that the user wants the data to be written to
     */
    public void output(String fileName) {
        try {
            //Create new writer with the given file name
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
            //Iterate through the list and write each game to the file
            for (int i = getCount() - 1; i > 0; i--) {
                bw.write(data[i].toString());
            }
            //Clear and close the file writer
            bw.flush();
            bw.close();
            System.out.println("File successfully written!");
        } catch (IOException e) {
            //If the file could not be opened check to see if user
            // wanted to print to the console
            if (fileName.isEmpty()) {
                //Iterate through the list printing them to the console
                for (int i = 0; i < getCount(); i++) {
                    System.out.println(data[i].toString());
                }
            } else {
                System.out.println("Invalid File");
            }
        }
    }

    /**
     * This file finds how many games there are that match the users given attribute
     * @param attribute The exact text the user wants to search for
     * @param column The column the user wants to search in
     */
    public void find(Comparable attribute, int column) {
        int counter = 0;
        //Iterate through the list to search
        for (int i = 0; i < getCount(); i++) {
            //Convert to a record so that it can become comparable
            GSRecord holder = (GSRecord) getData(i);
            Comparable temp = holder.getData()[column];
            //If they are matches than increase the counter
            if (temp.compareTo(attribute) == 0) {
                counter++;
            }
        }
        System.out.println("Matches found: " + counter);

    }

    /**
     * This method finds the top 5 games with the most sales in the year given by the user
     * @param performanceYear The year given by the user
     */
    public void performance(String performanceYear) {
        System.out.println("Top games for performance year: ");
    }

    /**
     * This method sorts the data using the column given by the user,
     * using selection sorting method
     * @param column The column the user wants to use as the sort parameter
     */
    public void sort(int column) {
        //Base cases
        if (data == null || count < 2) return;
        //Sort using selection sorting method
        int n = data.length;
        for (int i = n - 1; i >= 0; i--) {
            int iMax = i;
            for (int j = i - 1; j >= 0; j--) {
                try {
                    //Convert the data to GSRecord so that it can become comparable
                    GSRecord hold = (GSRecord) getData(j);
                    Comparable temp1 = hold.getData()[column];
                    hold = (GSRecord) getData(iMax);
                    Comparable temp2 = hold.getData()[column];
                    //Compare data if we need to change max
                    if (temp1.compareTo(temp2) > 0) {
                        iMax = j;
                    }
                } catch (Exception ignored) {}
            }

            try {
                //If the max is less than the iteration index then swap the data to correct positions
                if (iMax != i) {
                    GSRecord hold = (GSRecord) getData(i);
                    Comparable temp2 = hold.getData()[column];
                    data[i] = data[iMax];
                    data[iMax] = (T) temp2;
                }
            } catch (Exception ignored){}
        }
    }
}
