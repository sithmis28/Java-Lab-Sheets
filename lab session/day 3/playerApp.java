public class playerApp {
    public static void main(String[] args) {

        //object creation
        player p1=new player();
        //assing values to the object
        p1.name="Kusal";
        p1.jercyNumber=7;
        p1.score=85.5;
        
        System.out.println("Player 1 Details:");
        System.out.println("Name: "+p1.name);
        System.out.println("Jersey Number: "+p1.jercyNumber);
        System.out.println("Score: "+p1.score);
    }
}
