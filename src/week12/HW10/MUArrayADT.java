package week12.HW10;



public interface MUArrayADT <T> {

    /**
     * This method adds the given record to the array at the given index
     * @param record The record being added
     * @param index The index where the record will be added
     */
    void addAt(T record, int index);

    /**
     * This method replaces the record already stored at the given index
     * with the given record
     * @param record The record being added to the array
     * @param index The index that will be replaced
     */
    void replaceAt(T record, int index);

    /**
     * This method removes the record at the given index
     * @param index The index that will be removed
     */
    void removeAt(int index);

    /**
     * This method removes every record that matches the one given
     * @param record The record that will be removed
     */
    void remove(T record);

}
