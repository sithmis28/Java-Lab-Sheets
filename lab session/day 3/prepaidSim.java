public class prepaidSim {
    private int phoneNumber;
    private double balance;

    public prepaidSim(int phoneNumber, double balance) {
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void topup(double amount) {
        if(amount>0) {
            this.balance=balance + amount;
        }
    }
    public void makeCall(int minutes) {
        double cost = calculateCallCost(minutes);
        if (this.balance >= cost) {
            this.balance =this.balance - cost;
        } else {
            System.out.println("Error: Insufficient balance for this call.");
        }
    }

    
    private double calculateCallCost(int minutes) {
        return minutes * 2.50;
    }
}
