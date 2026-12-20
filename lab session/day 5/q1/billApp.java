package q1;

public class billApp {
    public static void main(String[] args) {
        //create a billcalculator object
        billcalculator cal=new billcalculator();
        
        //1.coustomer pass 'price' only
        double bill1=cal.calculateBill(100);
        System.out.println("Bill for single item: " + bill1);

        //2.coustomer pass 'price' and 'quantity'
        double bill2=cal.calculateBill(100, 5);
        System.out.println("Bill for multiple items: " + bill2);

        //3.customer pass 'price', 'quantity' and 'discountpercentage'
        double bill3=cal.calculateBill(100, 5, 10);
        System.out.println("Bill for multiple items with discount: " + bill3);
    }
}
