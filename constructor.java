class constructor {
    String name;
    int age;
    constructor(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Student name:" + name);
        System.out.println("Student age:" + age);

    }

    public static void main(String[] args) {
        constructor s1 = new constructor("ABC", 21);
        constructor s2 = new constructor("XYZ", 20);
        s1.display();
        s2.display();

    }
}

    

