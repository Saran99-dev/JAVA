import java.util.Scanner;
public class purchaseamount {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the purchase amount:");
        int amount = sc.nextInt();
        if(amount >=5000){
            System.out.print("you got a premiummembership discount of 20%.");  
            
            if(amount<5000){

            }
        
            System.out.print("you got a regularmembership discount of 10%.");

        }

    
}