import java.util.Scanner;
public class transpose {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        System.out.print("Enter rows:");
        int rows = sc.nextInt();
        
        System.out.print("Enter cols:");
        int cols = sc.nextInt();

        int[][]A = new int[rows][cols];

        System.out.print("Enter the elements of matrix:");
        for(int i = 0; i < rows;i++){
            for(int j = 0; j < cols;j++){
                A[i][j] = sc.nextInt();

            }
        }
        int[][] transpose = new int[cols][rows];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                transpose[j][i]=A[i][j];
            }
        }
        System.out.println("transpose the given matrix:");
        for(int i=0;i<cols;i++){
            for(int j=0;j<rows;j++){
                System.out.print(transpose[i][j]+ " ");
            }
            System.out.println();
        }
        sc.close();

        }

    }
}
