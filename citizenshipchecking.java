import java.util.Scanner;
public class citizenshipchecking {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age:");
        int age = sc.nextInt();
        System.out.print("Enter your country:");
        String country = sc.next();
        if(age>=18){
            if(country.equals("India")){
                System.out.print("You are eligible for voting and citizenship.");
            }else{
                System.out.print("You are not eligible for voting or citizenship.");
            }
        }else{
            System.out.print("You are not eligible for voting or citizenship.");
        }

    }
    
}
