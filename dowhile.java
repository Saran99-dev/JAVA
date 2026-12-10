import java.util.Scanner;
public class dowhile {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("--menu--");
            System.out.println("1. mutton briyani");
            System.out.println("2. chicken gravy");
            System.out.println("3. paper masala");
            System.out.println("4. exit");
            System.out.println("enter your choice");
            choice = sc.nextInt();

        } while (choice != 0);
        sc.close();
    }
    
}
