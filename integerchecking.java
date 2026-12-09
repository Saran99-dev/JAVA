import java.util.Scanner;
public class integerchecking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer:");
        int number = sc.nextInt();
        String result = (number % 2 == 0) ? "even" : "odd";
        System.out.println("The integer is " + result);
        sc.close();
    }
}