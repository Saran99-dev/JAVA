import java.util.Scanner;
public class markeligible {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your marks:");
        int marks = sc.nextInt();
        if(marks >= 50){
            System.out.print("pass");
            if(marks >= 75){
                System.out.print(" and you are eligible for scholarship.");
            }else{
                System.out.print(" and you are not eligible for scholarship.");
            }
        }
        else{
            System.out.print("fail");
        }
        sc.close();
    }
}
