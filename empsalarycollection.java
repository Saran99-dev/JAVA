 import java.util.*;

public class empsalarycollection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> salary = new ArrayList<>();

        System.out.print("Enter 5 salaries:");
        for (int i = 0; i < 5; i++) {
            salary.add(sc.nextInt());
        }

        System.out.println("All salaries: " + salary);
        System.out.println("Number of salaries: " + salary.size());
        System.out.println("25000 exists: " + salary.contains(25000));
        salary.set(0, 50000);  
        System.out.println("After update: " + salary);
        sc.close();
    }
}

