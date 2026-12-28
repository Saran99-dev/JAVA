interface student {
    void study();
}

interface employee {
    void work();
}

class personImpl implements student, employee {

    public void study() {
        System.out.println("I'm from AIDS");
    }

    public void work() {
        System.out.println("Working in digital marketing");
    }
}

public class interfaceperson {
    public static void main(String[] args) {

        personImpl p = new personImpl();

        p.study();
        p.work();
    }
}