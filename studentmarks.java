public class studentmarks {
    private int mark = 90;

    public void displaymark() {
        System.out.println("displaymark:" + mark);
    }

    public static void main(String[] args) {
        studentmarks s1 = new studentmarks();
        s1.displaymark();
    }
}
