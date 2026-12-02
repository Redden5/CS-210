package week2.Lecture.ATMExamples;

public interface ATM {

    double FEE = 0.025;

    /**
     * Deposit money to the bank account.
     * @param amount
     */
    public abstract void deposit(int amount);

    /**
     * Take money out of bank account if there is enough.
     * @param amount
     */
    public abstract void withdraw(int amount);

    /**
     * Check the balance of the bank account.
     * @return
     */
    int getBalance();
}
