import java.util.*;
public class salarycollection {
    public static void main(String[] args){
        ArrayList<Integer> salary = new ArrayList<>();
        salary.add(500000);
        salary.add(60000);
        salary.add(30000);
        salary.add(55000);
        salary.add(70000);
        
        
        System.out.println("salaries"+salary);
        System.out.println("no of salaries :"+salary.size());
        System.out.println(" "+salary.contains(25000));
        salary.set(3,80000);
        System.out.println("update"+salary);

    }


    
}
