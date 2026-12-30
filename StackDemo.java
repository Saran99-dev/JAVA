import java.util.Scanner;
import java.util.Stack;
public class StackDemo {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Stack<Integer> stack = new Stack<>();
            System.out.println("Enter 5 numbers:");
            for (int i = 0; i < 5; i++) {
                stack.push(sc.nextInt());
            }
            System.out.println("Stack (bottom to top): " + stack);
            System.out.println("Enter the number to search:");
            int key = sc.nextInt();
            int position = stack.search(key);
            if (position == -1) {
                System.out.println(key + " is not in the stack.");
            } else {
                System.out.println(key + " is at position " + position + " from the top.");
            }
            int removed = stack.pop();
            System.out.println("Removed top number: " + removed);
            System.out.println("Stack after removal: " + stack);
        }
    }
}




