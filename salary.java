package Day9;

import java.util.Scanner;

public class salary {


class Employee {
    String name;
    double basicSalary;

    void getDetails(Scanner sc) {
        System.out.print("Enter employee name: ");
        name = sc.next();

        System.out.print("Enter basic salary: ");
        basicSalary = sc.nextDouble();
    }

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        System.out.println("Enter Employee 1 Details:");
        e1.getDetails(sc);

        System.out.println("Enter Employee 2 Details:");
        e2.getDetails(sc);

        System.out.println("Enter Employee 3 Details:");
        e3.getDetails(sc);

        Employee highest = e1;

        if (e2.basicSalary > highest.basicSalary) {
            highest = e2;
        }

        if (e3.basicSalary > highest.basicSalary) {
            highest = e3;
        }

        System.out.println("\nEmployee with Highest Salary:");
        highest.display();

        sc.close();
    }
}

    
}
