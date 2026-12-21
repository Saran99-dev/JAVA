public class parathesisconstuctor {
    String name;
    int age;

    parathesisconstuctor(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }

    public static void main(String[] args) {
        parathesisconstuctor s1 = new parathesisconstuctor("ABC", 30);
        parathesisconstuctor s2 = new parathesisconstuctor("DEF", 20);
        s1.display();
        s2.display();
    }
}
