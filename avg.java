import java.util.*;
public class avg {
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter numbers separated by spaces:");
            String input = sc.nextLine();
            String[] numbers = input.split(" ");
            System.out.println("enter list:" + input);
            List<Integer> validNumbers = new ArrayList<>();
            for (String s : numbers) {
                try{
                    validNumbers.add(Integer.valueOf(s));  
                } catch (NumberFormatException e) {
                    System.out.println("Error: Invalid input: " + s);        
                }
            }
            if (validNumbers.isEmpty()){
                System.out.println("No valid integer to calculate average");
            }else{
                double sum = 0;
                for ( int number : validNumbers){
                    sum += number;
                }
                double average = sum / validNumbers.size();
                System.out.println("Average: " + average);
            }
        }
    }
}



