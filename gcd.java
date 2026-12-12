import java.util.Scanner;

public class gcd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int first = scanner.nextInt();
        System.out.print("Enter second number: ");
        int second = scanner.nextInt();

        while (second != 0) {
            int remainder = first % second;
            first = second;
            second = remainder;
        }

        System.out.println("GCD: " + Math.abs(first));
        scanner.close();
    }
}
