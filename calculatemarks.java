public class calculatemarks {
    void calculator(int a, int b){
        int total = a + b;
        System.out.println("Total Marks:"+ total);
    }
    void calculator(int a,int b,int c){
        int total = a+b+c;
        double avg = total/3.0;
        System.out.println("Total Marks:"+total);
        System.out.println("avg mark:"+avg);
    }
    public static void main(String[] args) {
        calculatemarks s = new calculatemarks();
        s.calculator(55,64);
        s.calculator(24,76,43);
    }
}

