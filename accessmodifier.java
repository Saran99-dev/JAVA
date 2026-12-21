class accessmodifier {
    private int salary = 300000;
    int age = 20;
    protected String dept = "AI&DS";
    public String name = "srisaran";

    public void displayDetails() {
        System.out.println(salary);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(name);

    }

    public static void main(String[] args) {
        accessmodifier e = new accessmodifier();
        e.displayDetails();
        System.out.println("Name:" + e.name);
        System.out.println("Age:" + e.age);
        System.out.println("Department:" + e.dept);

    }
}
