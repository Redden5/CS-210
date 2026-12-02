package week12.HW10;

public interface GSRecordArrayADT {

    /**
     * This method gets the length of the array
     * @return the length of array
     */
    int getLength();

    /**
     * This method accesses the record at the given index of the array
     * @param i The index to access record
     * @return The record at the given index
     */
    GSRecord getRecord(int i);

    /**
     * This method adds a given record to the array, checking the size of the
     * array and doubling the size to dynamically fit the records.
     * @param record The record being added
     */
    void addRecord (GSRecord record);

    /**
     * This method compares the games based on their title and console.
     * @param record1 First record being compared.
     * @param record2 Second record being compared.
     * @return True if they are the same, false if not.
     */
    boolean isSameGame(GSRecord record1, GSRecord record2);

    /**
     * This method checks to see if the numbers about the game is valid.
     * @param record Record being examined.
     * @return True if the data is valid, false if not.
     */
    boolean isValidNumbers(GSRecord record);

    /**
     * Checks to see if the dates are valid
     * @param record Record being checked
     * @return True if they are valid, false if not.
     */
    boolean isValidDates(GSRecord record);

    /**
     * Checks for unknown values in the game data
     * @param record The record being checked
     * @return True if they are valid, false if not
     */
    boolean checkForUnknown (GSRecord record);

    /**
     * This method checks to make sure the sales added up are equal to the total sales
     * @param record The record being checked
     * @return True if they are equal false if not
     */
    boolean saleVerification(GSRecord record);

    /**
     * This method doubles the size of the array when it is needed
     */
    void doubleGSRecords ();

}
