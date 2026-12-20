public class movie {

    private String title;
    private String genere;
    private int duration;

    public movie(){
        this.title = "";
        this.genere = "";
        this.duration = 0;
    }

    public movie(String title, String genere, int duration){
        this.title = title;
        this.genere = genere;
        this.duration = duration;
    }
    public void displayDetails(){
        System.out.println("Title: " + this.title);
        System.out.println("Genere: " + this.genere);
        System.out.println("Duration: " + this.duration);
    }
}