public class inheritenceemployee {
    String empName = "maxxyy";
    int empId = 1401;
    double salary = 300000;

    void inheritenceemployee() {
        System.out.println(empName);
        System.out.println(empId);
        System.out.println(salary);
    }

    public static void main(String[] args) {
        Manager manager = new Manager();
        developer developer = new developer();
        manager.inheritenceemployee();
        developer.inheritenceemployee();
    }
}

class Manager extends inheritenceemployee {

}

class developer extends inheritenceemployee {

}

