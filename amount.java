public class amount {
    public static void main(String[] args) {
        int totalAmount =5000;
        int quantity = 0;
        try {
            System.out.println("order process started");
            try {
                int priceperitem = totalAmount/quantity;
                System.out.println("price for item"+ priceperitem);
            } catch (ArithmeticException e) {
                System.out.println("quantity cannot be zero");
            }
            System.out.println("oder details checked");
            int[] orderIds ={101,102,103};
            System.out.println("orderid"+orderIds[5]);
        } catch (Exception e) {
            System.out.println("error : unable to process the order");
        }
        System.out.println("Application completed");
    }}
