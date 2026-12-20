public class movieApp {
    public static void main(String[] args) {
        movie movie1 = new movie("Inception", "Sci-Fi", 148);
        movie movie2 = new movie("The Godfather", "Crime", 175);

        System.out.println("Movie 1 Details:");
        movie1.displayDetails();

        System.out.println("Movie 2 Details:");
        movie2.displayDetails();
    }
}
