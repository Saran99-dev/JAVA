package Day9;
public class Area {

    // Area of Circle
    static double calculateArea(double radius) {
        return 3.14 * radius * radius;
    }

    // Area of Rectangle
    static int calculateArea(int length, int breadth) {
        return length * breadth;
    }

    // Area of Square
    static int calculateArea(int side) {
        return side * side;
    }

    public static void main(String[] args) {

        System.out.println("Area of Circle: " + calculateArea(5.0));

        System.out.println("Area of Rectangle: " + calculateArea(10, 5));

        System.out.println("Area of Square: " + calculateArea(4));
    }
}


