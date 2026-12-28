
class Person {
    String name;
    int age;

    Person(String n, int a) {
        name = n;
        age = a;
    }
}

class Student extends Person {
    int rollNumber;
    int mark1, mark2, mark3;

    Student(String n, int a, int r, int m1, int m2, int m3) {
        super(n, a);
        rollNumber = r;
        mark1 = m1;
        mark2 = m2;
        mark3 = m3;
    }

    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    void displayDetails() {
        double avg = calculateAverage();

        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.printf("Average: %.2f%n", avg);

        if (avg >= 90)
            System.out.println("Grade: A");
        else if (avg >= 75)
            System.out.println("Grade: B");
        else if (avg >= 50)
            System.out.println("Grade: C");
        else
            System.out.println("Grade: Fail");
    }
}

public class stdrelation {
    public static void main(String[] args) {
        Student s = new Student("Kumar", 20, 101, 90, 85, 95);
        s.displayDetails();
    }
}
