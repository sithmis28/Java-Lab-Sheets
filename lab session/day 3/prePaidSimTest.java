public class prePaidSimTest {
    public static void main(String[] args) {
        PrePaidSim Sim = new PrePaidSim("John Doe", "1234567890", 50.0);
       
        
        
        System.out.println(" Initial State of the PrePaidSim Object ");
        System.out.println("Phone Number: " + Sim.getPhoneNumber());
        System.out.println("Balance: Rs. " + Sim.getBalance());

       
        Sim.topUp(300.00);
        System.out.println( After Top-Up (Rs. 300.00) ");
        System.out.println("Balance: Rs. " + Sim.getBalance());

       
        Sim.makeCall(20); 
        System.out.println(" After 20-Minute Call ");
        System.out.println("Balance: Rs. " + Sim.getBalance());
        
    }
}
