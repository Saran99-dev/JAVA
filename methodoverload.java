public class methodoverload {
    int num(int a , int b){
        return a + b;
    }
    int num(int a, int b, int c){
        return a*b*c;

    }
    double num(double a,double b){
        return a + b;
    }
    public static void main(String[] args) {
        methodoverload ad = new methodoverload();
        System.out.println(ad.num(25,43));
        System.out.println(ad.num(4,7,3));
        System.out.println(ad.num(45.2,22.4));

    }

    
}
