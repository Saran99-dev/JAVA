import java.util.Scanner;
public class largestnumchecking {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number:");
        int num1 = sc.nextInt();
        System.out.print("Enter second number:");
        int num2 = sc.nextInt();
        System.out.print("Enter third number:");
        int num3 = sc.nextInt();
        int max;
        if(num1 > num2){
            if(num1 > num3){
                max = num1;
            }else{
                max = num3;
            }
            
        }
        else{
            if(num2 > num3){
                max = num2;
            }else{
                max = num3;
            }
        }
    }
}
