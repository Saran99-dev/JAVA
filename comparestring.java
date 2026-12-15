public class comparestring {
    public static void main(String[] args) {
        String s1 = "java";
        String s2 = "ABC";
        String s3 = "java";
        String s4 = new String("java");
        String s5 = new String("python");
        String s6 = "java";

        System.out.println(s1==s2);
        System.out.println(s1==s4);
        System.out.println(String.valueOf(s1.equals(s4)));
        System.out.println(String.valueOf(s3.equals(s4)));
        System.out.println(String.valueOf(s1.equalsIgnoreCase(s6)));
        

    }
}
