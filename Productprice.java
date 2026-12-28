import java.util.Scanner;
public class Productprice {
    public static void main(String[] args) {
        final int PRICE = 100;

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter product quantity: ");
            int quantity = sc.nextInt();

            try {
                if (quantity <= 0) {
                    throw new IllegalArgumentException("Quantity must be greater than zero");
                }
                long totalPrice = (long) quantity * PRICE;
                System.out.println("Total price: " + totalPrice);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}



