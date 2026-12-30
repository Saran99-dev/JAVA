import java.util.*;

public class iteratorupdate {
    public static void main(String[] args) {
        ArrayList<String> student = new ArrayList<>();
        student.add("Sudhan");
        student.add("Maxxyy");
        student.add("Vasanth");
        student.add("Pratheesh");

        ListIterator<String> iterator = student.listIterator();
        while (iterator.hasNext()) {
            String name = iterator.next();
            if (name.equals("Maxxyy")) {
                iterator.remove();
            }
        }
        System.out.println("updated student list");
        System.out.println(student);
    }
}
