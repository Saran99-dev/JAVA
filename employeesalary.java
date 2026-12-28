class Employee {
    String employeeName;

    // Parameterized constructor
    Employee(String employeeName) {
        this.employeeName = employeeName;
    }

    void calculateSalary() {
        System.out.println("Calculating salary");
    }
}

class FullTimeEmployee extends Employee {
    double basicSalary, bonus;

    FullTimeEmployee(String employeeName, double basicSalary, double bonus) {
        super(employeeName);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    void calculateSalary() {
        double salary = basicSalary + bonus;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + salary);
    }
}

class PartTimeEmployee extends Employee {
    double hoursWorked, hourlyRate;

    PartTimeEmployee(String employeeName, double hoursWorked, double hourlyRate) {
        super(employeeName);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    void calculateSalary() {
        double salary = hoursWorked * hourlyRate;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + salary);
    }
}

public class employeesalary {
    public static void main(String[] args) {

        // Parent class references
        Employee e1 = new FullTimeEmployee("Arun", 30000, 5000);

        Employee e2 = new PartTimeEmployee("Priya", 80, 200);

        // Runtime polymorphism
        e1.calculateSalary();

        e2.calculateSalary();
    }
}
