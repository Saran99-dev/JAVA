
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    static int computerChoice() {
        Random r = new Random();
        return r.nextInt(3);
    }
    static String getChoice(int choice) {
        if (choice == 0)
            return "Rock";
        else if (choice == 1)
            return "Paper";
        else
            return "Scissors";
    }
    static void findWinner(int user, int computer) {

        if (user == computer) {
            System.out.println("It's a Draw!");
        }
        else if ((user == 0 && computer == 2) ||
                 (user == 1 && computer == 0) ||
                 (user == 2 && computer == 1)) {
            System.out.println("You Win!");
        }
        else {
            System.out.println("Computer Wins!");
        }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("0 - Rock");
        System.out.println("1 - Paper");
        System.out.println("2 - Scissors");

        System.out.print("Enter your choice: ");
        int user = sc.nextInt();

        if (user < 0 || user > 2) {
            System.out.println("Invalid Choice!");
        }
        else {
            int computer = computerChoice();

            System.out.println("Your choice: " + getChoice(user));
            System.out.println("Computer choice: " + getChoice(computer));

            findWinner(user, computer);
        }

        sc.close();
    }
}

