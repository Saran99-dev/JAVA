public class exception2 {
    public static void main(String[] args) {
        try {
            int result = 10/0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("cant divide by zero");
        }finally{
            System.out.println("Execution completed");
        }
    }
}
