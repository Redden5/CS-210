package week12.HW10;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class MUHashTable <T>{

    //Create an MUArray of MULinkedLists to hold data and resolve collisions
    private MUArray<Object> table;
    private int size;
    private int count;
    private double maxLoadFactor;
    private double minLoadFactor;

    //Constructor
    public MUHashTable (int size, double maxLoadFactor, double minLoadFactor) {
        this.table = new MUArray<>(Object.class, size);
        this.size = size;
        this.count = 0;
        this.maxLoadFactor = maxLoadFactor;
        this.minLoadFactor = minLoadFactor;
    }

    /**
     * This method takes a GSRecord and its hashcode and adds it to the hash table while handling any collisions
     * @param record
     * @param hashCode
     */
    public void add(GSRecord record, int hashCode) {
        //Use modulus technique to find the right bucket for the item
        int index = Math.abs(hashCode % size);
        MULinkedListNode node = new MULinkedListNode(record);
        //If the bucket is empty then add it
        if (table.getData(index) == null) {
            table.addAt(node, index);
        //If the bucket is not empty then handle the collision by adding it to a linked list
        } else {
            MULinkedListNode tempNode = (MULinkedListNode) table.getData(index);
            tempNode.setNext(node);
        }

        count++;
    }

    /**
     * This method either writes the data to the given file with a formatted output or to the console for debugging if fileName is null
     * @param fileName
     */
    public void output(String fileName) {
            try {
                if (fileName != null) {
                    BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
                    //Iterate through the data and write it to the file using the given format
                    for (int i = 0; i < size; i++) {
                        MULinkedListNode temp = (MULinkedListNode) table.getData(i);
                        GSRecord tempRecord = (GSRecord) temp.getData();
                        bw.write("Key: " + tempRecord.getData()[1] + ", " + tempRecord.getData()[2]);
                        bw.write("Value: " + tempRecord + "\n");
                        if (temp.getNext() != null) {
                            //Display the collisions that were added to the list
                            System.out.println("OVERFLOW");
                            temp = temp.getNext();
                            while (temp != null) {
                                tempRecord = (GSRecord) temp.getData();
                                bw.write("Key: " + tempRecord.getData()[1] + ", " + tempRecord.getData()[2]);
                                bw.write("Value: " + tempRecord + "\n");
                                temp = temp.getNext();
                            }
                        }
                    }
                    bw.flush();
                    bw.close();
                } else {
                    //Same as thing as writing the file, just to the console this time
                    for (int i = 0; i < size; i++) {
                        MULinkedListNode temp = (MULinkedListNode) table.getData(i);
                        GSRecord tempRecord = (GSRecord) temp.getData();
                        System.out.println("Key: " + tempRecord.getData()[1] + ", " + tempRecord.getData()[2]);
                        System.out.println("Value: " + tempRecord + "\n");
                        if (temp.getNext() != null) {
                            System.out.println("OVERFLOW");
                            temp = temp.getNext();
                            while (temp != null) {
                                tempRecord = (GSRecord) temp.getData();
                                System.out.println("Key: " + tempRecord.getData()[1] + ", " + tempRecord.getData()[2]);
                                System.out.println("Value: " + tempRecord + "\n");
                                temp = temp.getNext();
                            }
                        }
                    }
                }
        } catch (IOException e) {
            System.out.println("Invalid File");
        } catch (NullPointerException ignored) {}
    }
}
