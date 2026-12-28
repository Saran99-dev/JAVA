import java.util.Scanner;

public class BankWithdrawal {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter account balance: ");
            double balance = sc.nextDouble();

            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();

            try {
                if (amount > balance || amount <= 0) {
                    throw new IllegalArgumentException("Invalid withdrawal amount: " + amount);
                }
                balance -= amount;
                System.out.println("Remaining balance: " + balance);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
