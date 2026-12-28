public class exception {
    public static void main(String[] args) {
        int a = 10;
        int b =2;
        try {
            int result = a / b;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("cannot divide by zero");                               
        }
        System.out.println("program completed");
    }
}
