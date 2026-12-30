import java.util.*;
public class course {
    public static void main(String[] args) {
        HashSet<String>course = new HashSet<>();
        course.add("JAVA");
        course.add("PYTHON");
        course.add("C++");
        course.add("C");

        System.out.println("Is JAVA available? " + course.contains("JAVA"));
        course.remove("C");
        System.out.println("course:" + course);
        System.out.println("Total course:" + course.size());


    }
}
