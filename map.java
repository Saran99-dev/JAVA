import java.util.*;

public class map {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();
        students.put(10, "abc");
        students.put(10, "zyx");
        students.put(10, "aaa");
        students.put(10, "yyy");

        System.out.println("Display all student records");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println(students.get(102));
        System.out.println(students.containsKey(103));
        students.put(103, "EEE");
        System.out.println(students.get(103));
    }
}
