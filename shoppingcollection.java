import java.util.*;
public class shoppingcollection {
    public static void main(String[] args){
    ArrayList<String> items = new ArrayList<>();
    items.add("oil");
    items.add("milk");
    items.add("snacks");
    items.add("fruits");
    items.add("vegetables");

    System.out.println("the items are"+items);//display
    System.out.println("count "+items.size());//no of size
    items.set(1, "butter");//update
    System.out.println("update"+items);
    System.out.println("it is " + items.contains("fruits"));//contain elements
    items.remove(4);
    System.out.println("removed"+items);

}

    
}
