import java.util.Scanner;
class EmployeeSalary{
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter employee name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) {
                throw new StringIndexOutOfBoundsException();
            }
            try{
                System.out.print("Enter basic salary: ");
                double basicSalary = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Enter bonus: ");
                double bonus = Double.parseDouble(sc.nextLine().trim());
                if (basicSalary < 0 || bonus < 0) {
                    throw new NegativeArraySizeException();
                }
                double finalSalary = basicSalary + bonus;
                System.out.println("Employee Name: " + name);
                System.out.println("Final Salary: " + finalSalary);
            }catch (NumberFormatException e) {
                System.out.println("Invalid input! Salary and bonus must be numbers.");
            }
        }catch (StringIndexOutOfBoundsException e) {
            System.out.println("Invalid employee details: name cannot be empty.");
        }catch (NegativeArraySizeException e) {
            System.out.println("Invalid employee details: salary and bonus cannot be negative.");
        }
    }
}