package q3;

public class payRoll {
    public static void main(String[] args) {
        employee emp=new employee("John", 50000);
        manager mgr=new manager("Mike", 60000, 10000);

        employee e1=emp;
        employee e2=mgr;
        
        System.out.println(e1.getName()+" 's Salary: " + e1.calculateSalary(0));
        System.out.println(e2.getName()+" 's Salary: " + e2.calculateSalary(0));
    }
}
        
