class multilevel {
    String Name = "Maxxyy";
    int Id = 1401;
    double salary = 200000;

    void displayemployee() {
        System.out.println(Name);
        System.out.println(Id);
        System.out.println(salary);
    }
        public static void main(String[] args) {
            developer d = new developer();
            d.displayemployee();
            d.display();
            d.displaydeveloper();
        }
}

class manager extends multilevel {
    void display() {
        System.out.println("manager");
    }
}

class developer extends manager {
    void displaydeveloper() {
        System.out.println("developer");
    }
}

