public class student {
    String name;
    int rollNumber;
    double mark;

    void studentname(){
        System.out.println("StudentName:" + name);
        System.out.println("rollNumber:" + rollNumber);
        System.out.println("mark:" + mark);
    }
    public static void main(String[] args) {
        student st = new student();
        st.name = "maxxyy";
        st.rollNumber = 123456;
        st.mark = 98.4;
        st.studentname();


    }
}

