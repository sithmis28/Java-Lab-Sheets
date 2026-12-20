public class cafeOrderApp {
    public static void main(String[] args) {
        cafeOrder order1 = new cafeOrder("Cappuccino", 3.5);
        cafeOrder order2 = new cafeOrder("Latte", 4.0, 2);

        System.out.println("Order 1 Details:");
        order1.displayOrder();

        System.out.println("Order 2 Details:");
        order2.displayOrder();
    }
}
