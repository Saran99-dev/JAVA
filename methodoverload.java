public class methodoverload {
    static int num(int a , int b){
        return a + b;
    }
    static int num(int a, int b, int c){
        return a*b*c;

    }
    static double num(double a,double b){
        return a + b;
    }
    public static void main(String[] args) {
        System.out.println(num(25,43));
        System.out.println(num(4,7,3));
        System.out.println(num(45.2,22.4));

    }

    
}
