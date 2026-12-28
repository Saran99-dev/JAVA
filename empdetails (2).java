class Employee {
    String name;
    int employeeId;
    int salary;

    Employee(String n, int id, int s) {
        name = n;
        employeeId = id;
        salary = s;
    }
}
class Manager extends Employee {
    int bonus;

    Manager(String n, int id, int s, int b) {
        super(n, id, s);
        bonus = b;
    }

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateTotalSalary());
    }

    int calculateTotalSalary() {
        return salary + bonus;
    }
}

class testhw1 {
    public static void main(String[] args) {
        Manager m = new Manager("Arun", 101, 30000, 5000);
        m.display();
    }
}

