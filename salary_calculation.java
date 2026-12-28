import java.util.Scanner;

class Employee {
    protected String name;
    protected double baseSalary;
    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    double calculateSalary() { return baseSalary; }
}
class Manager extends Employee {
    Manager(String name, double baseSalary) { super(name, baseSalary); }
    @Override
    double calculateSalary() { return baseSalary * 2.20; }
}
class Intern extends Employee {
    Intern(String name, double baseSalary) { super(name, baseSalary); }
    @Override
    double calculateSalary() { return baseSalary * 0.50; }
}
public class salary_calculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        double total = 0;
        for (int i = 0; i < num; i++) {
            String type = sc.next(), name = sc.next();
            double base = sc.nextInt();
            Employee e = type.equals("E") ? new Employee(name, base)
                       : type.equals("M") ? new Manager(name, base)
                       : new Intern(name, base);
            double salary = e.calculateSalary();
            System.out.printf("%s %.2f%n", e.name, salary);
            total += salary;
        }
        System.out.printf("Total %.2f%n", total);
        sc.close();
    }
}
