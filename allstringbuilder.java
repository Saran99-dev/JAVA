public class allstringbuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("sudhan");
        sb.append(" is a student");
        System.out.println(sb);
        sb.insert(0,"V");
        System.out.println(sb);
        sb.delete(0,7);
        System.out.println(sb);
        sb.deleteCharAt(1);
        System.out.println(sb);
        sb.replace(0,4,"sudhan is a");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        System.out.println(sb.capacity());
        System.out.println(sb.length());
        sb.setCharAt(1, 'S');
        System.out.println(sb);

        
    }
}
