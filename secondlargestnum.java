
import java.util.Scanner;
public class secondlargestnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows:");
        int rows = sc.nextInt();

        System.out.println("Enter cols:");
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        System.out.println("Enter matrix elements:");
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {

                if(arr[i][j] > max) {
                    second = max;
                    max = arr[i][j];
                }
                else if(arr[i][j] > second && arr[i][j] != max) {
                    second = arr[i][j];
                }
            }
        }

        if(second == Integer.MIN_VALUE) {
            System.out.println("Second largest number does not exist");
        }
        else {
            System.out.println("Second largest number: " + second);
        }

        sc.close();
    }
}
