package task2;

public class bankAccount {
    //1.privet fields-> nobody can access it directly
    private String accountNumber;
    private double balance;

    //non-parameterized constructor ->
    public bankAccount() {
        this.accountNumber = "";
        this.balance = 0.0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}
