import java.util.TreeSet;
class ProductPrices {
    public static void main(String[] args) {
        TreeSet<Double> prices = new TreeSet<>();
        prices.add(599.99);
        prices.add(149.50);
        prices.add(999.00);
        prices.add(49.75);
        prices.add(299.00);
        prices.add(149.50); 
        System.out.println("Ascending order : " + prices);
        System.out.println("Descending order: " + prices.descendingSet());
        System.out.println("Smallest price  : " + prices.first());
        System.out.println("Largest price   : " + prices.last());
    }
}