class constructorstudent {
    String name;
    int age;

    void display() {
        System.out.println("Student name:" + name);
        System.out.println("Student age:" + age);
    }

    public static void main(String[] args) {
        constructorstudent s1 = new constructorstudent();
        s1.display();
    }
}
