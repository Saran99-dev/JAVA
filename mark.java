public class mark {
    public static void main(String[] args) {
        int[] marks = {85, 90, 78, 95, 88};
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        int total = sum;
        double avg = (double) total / marks.length;
        System.out.println("Total marks: " + total);
        System.out.println("Average marks: " + avg);
    }
}
