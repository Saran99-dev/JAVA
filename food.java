class food {
    void fav(){
        System.out.println("my fav food is briyani");
    }
    
}
class briyani extends food{
    void tasty(){
        System.out.println("briyani is very tasty");
    }
}
class zawarma extends briyani{
    void eat(){
        System.out.println("I eat briyani over zawarma");
    }
}
class Main{
    public static void main(String[] args) {
        briyani b = new briyani();
        zawarma z = new zawarma();
        b.fav();
        b.tasty();
        z.eat();
  
    }
}
