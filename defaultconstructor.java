public class defaultconstructor {
    String name;
    int age;

    void display(){
        System.out.println(name);
        System.out.println(age);
    }

    public static void main(String[] args){
        defaultconstructor s1 = new defaultconstructor();
        s1.display();
    }
}
