package week2.Lecture.ATMExamples;

import week2.Lecture.ATMExamples.ATM;

public class BoAATM implements ATM {

    /**
     * Deposit money to the bank account.
     *
     * @param amount
     */
    @Override
    public void deposit(int amount) {

    }

    /**
     * Take money out of bank account if there is enough.
     *
     * @param amount
     */
    @Override
    public void withdraw(int amount) {

    }

    /**
     * Check the balance of the bank account.
     *
     * @return
     */
    @Override
    public int getBalance() {
        return 0;
    }

    public boolean transfer (int account, int amount) {
        return false;
    }
}
