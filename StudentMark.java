import java.util.InputMismatchException;
import java.util.Scanner;

// Custom checked exception
class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

public class StudentMark {
    static final int PASS_MARK = 40;

    // Throws the custom exception if marks are outside 0-100
    static void checkResult(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100. You entered: " + marks);
        }

        if (marks >= PASS_MARK) {
            System.out.println("Result: Passed");
        } else {
            System.out.println("Result: Failed");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter student marks: ");
            int marks = sc.nextInt();
            checkResult(marks);
        } catch (InvalidMarksException e) {
            System.out.println("InvalidMarksException: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Please enter a whole number.");
        } finally {
            sc.close();
        }
    }
}

