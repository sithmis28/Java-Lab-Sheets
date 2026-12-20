package q3;

public class manager extends employee {
    private double bonus;

    public double getBonus() {return bonus;}
    public void setBonus(double bonus) {this.bonus = bonus;}

    public manager(String name, double basicsalary, double bonus) {
        super(name, basicsalary);
        this.bonus = bonus;
    }
    @Override 
    public double calculateSalary() {
        return getBasicsalary() + bonus;
    }
}
