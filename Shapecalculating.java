import java.util.Scanner;
abstract class Shape {
    abstract double area(Scanner sc);
    double read(Scanner sc, String label) {
        System.out.print("Enter " + label + ": ");
        return sc.nextDouble();
    }
}
class Circle extends Shape {
    @Override
    double area(Scanner sc) {
        double r = read(sc, "radius of circle");
        return Math.PI * r * r;
    }
}
class RectangleShape extends Shape {
    @Override
    double area(Scanner sc) {
        return read(sc, "length of rectangle") * read(sc, "breadth of rectangle");
    }
}
class Triangle extends Shape {
    @Override
    double area(Scanner sc) {
        return 0.5 * read(sc, "base of triangle") * read(sc, "height of triangle");
    }
}
public class Shapecalculating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String result = "\n", largest = "";
        double max = -1;
        for (Shape s : new Shape[]{ new Circle(), new RectangleShape(), new Triangle() }) {
            double a = s.area(sc);
            String name = s.getClass().getSimpleName().replaceFirst("Shape$", "");
            result += String.format("Area of %s: %.2f%n", name, a);
            if (a > max) {
                max = a;
                largest = name;
            }
        }
        System.out.print(result);
        System.out.printf("Largest shape: %s (%.2f)%n", largest, max);
        sc.close();
    }
}