package week12.HW10;

import java.util.Arrays;

public class GSRecord {
    //Variables being used
    private int idNumber;
    private String [] data;
    private boolean saleVerify;

    //Constructor
    public GSRecord(int idNumber, String[] data, boolean saleVerify) {
        this.idNumber = idNumber;
        this.data = data;
        this.saleVerify = saleVerify;
    }

    //Getters and setters
    public int getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(int idNumber) {
        this.idNumber = idNumber;
    }

    public String[] getData() {
        return data;
    }

    public void setData(String[] data) {
        this.data = data;
    }

    public boolean getSaleVerify() {
        return saleVerify;
    }

    public void setSaleVerify(boolean saleVerify) {
        this.saleVerify = saleVerify;
    }

    /**
     * This method converts the given GSRecord to a formatted string that can be
     * printed to the console
     * @return The GSRecord in a string
     */
    public String toString() {
        String tempString;
        String dataString;
        dataString = String.join(";", data);
        tempString = String.join(";", Integer.toString(idNumber), dataString, Boolean.toString(saleVerify));
        return tempString;
    }
}
