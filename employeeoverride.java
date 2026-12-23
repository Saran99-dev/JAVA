class Employee {
    void calculateBonus(double salary) {
        System.out.println("Employee Bonus");
    }
}
class Manager extends Employee {
    @Override
    void calculateBonus(double salary) {
        double bonus = salary * 15 / 100;
        System.out.println("Salary: " + salary);
        System.out.println("Manager Bonus: " + bonus);
    }
}
public class employeeoverride {
    public static void main(String[] args) {
        Employee employee = new Manager();
        employee.calculateBonus(50000);
    }
}
