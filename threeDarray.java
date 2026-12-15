
import java.util.Scanner;
public class threeDarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter section:");
        int section = sc.nextInt();

        System.out.print("Enter rows:");
        int rows = sc.nextInt();
        
        System.out.print("Enter columns:");
        int columns = sc.nextInt();


        int[][][]arr = new int[section][rows][columns];
        
        System.out.println("Enter array elements:");
        for(int i = 0; i < section; i++) {
            for(int j = 0; j < rows; j++){
                for(int k = 0; k < columns; k++){
                    arr[i][j][k] = sc.nextInt();
                }
            }
            
        }
        System.out.println("The array is:");
        for(int i = 0;i < section;i++){
            for(int j = 0;j < rows;j++){
                for(int k = 0;k < columns;k++){
                    System.out.println(arr[i][j][k]+ " ");
                }
                System.out.println();
            }
            System.out.println();
        }
        sc.close();
    }
    
}
