package q1;

public class billcalculator {
    double calculateBill(double price) {
        return price;
    }
    public double calculateBill(double price, int quantity) {
        return price * quantity;

    }

    public double calculateBill(double price, int quantity, double discountpercentage) {
        double total = price * quantity;
        double discount = total * (discountpercentage / 100);
        return total - discount;
    }
}
