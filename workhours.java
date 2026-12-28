class worker {
    String employeeName;
    worker(String name) {
        employeeName = name;
    }
    void calculateSalary() {
        System.out.println("Salary");
    }
}
class FullTimeEmployee extends worker {
    double basicSalary, bonus;

    FullTimeEmployee(String name, double salary, double b) {
        super(name);
        basicSalary = salary;
        bonus = b;
    }
    @Override
    void calculateSalary() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + (basicSalary + bonus));
    }
}
class PartTimeEmployee extends worker {
    double hoursWorked, hourlyRate;
    PartTimeEmployee(String name, double hours, double rate) {
        super(name);
        hoursWorked = hours;
        hourlyRate = rate;
    }
    @Override
    void calculateSalary() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + (hoursWorked * hourlyRate));
    }
}
public class workhours {
    public static void main(String[] args) {
        worker e;
        FullTimeEmployee f = new FullTimeEmployee("Arun", 30000, 5000);
        PartTimeEmployee p = new PartTimeEmployee("Priya", 80, 200);
        e = f;
        e.calculateSalary();
        e = p;
        e.calculateSalary();
    }
}
