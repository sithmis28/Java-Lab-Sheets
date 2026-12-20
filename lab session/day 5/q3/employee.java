package q3;

public class employee {
    //private fields
    private String name;
    private double basicsalary;

    //default constructor
    public employee() {}

    //parameterized constructor
    public employee(String name, double basicsalary) {
        this.name = name;
        this.basicsalary = basicsalary;
    }
    //getter and setter methods
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public double getBasicsalary() {return basicsalary;}
    public void setBasicsalary(double basicsalary) {this.basicsalary = basicsalary;}

    public double calculateSalary(int overtimeHours) {
        return basicsalary+(overtimeHours*500);
    }
}