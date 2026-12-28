public class exceptiobnums{
    public static void main(String[] args){
        int[] numbers ={10,20,30};
        try{
            System.out.println(10 / 5);
            System.out.println(numbers[5]);
        }catch (ArithmeticException e){
            System.out.println("cannot divide by zero");                               
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array index");                               
        }
        System.out.println("program completed");
    }
}

