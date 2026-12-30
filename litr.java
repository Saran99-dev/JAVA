import java.util.*;
public class litr{
    public static void main(String[] args){
        ArrayList<String> subject = new ArrayList<>();
        subject.add("c++");
        subject.add("python");
        subject.add("java");
        subject.add("sql");
        ListIterator<String> itr = subject.listIterator();
        System.out.println("forward direction");
        while(itr.hasNext()){
          System.out.println(itr.next());
            }
        
        System.out.println();
        System.out.println("Backwarddirection");
       while(itr.hasPrevious()){
        System.out.println(itr.previous());
       }
    }
}