import java.util.Scanner;

public class PasswordValidator {

    static void validatePassword(String password) {
        if (password.length() < 8) {
            throw new IllegalArgumentException("password must contains atleast 8 characters");
        }
        System.out.println("password accepted");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        try {
            validatePassword(password);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}