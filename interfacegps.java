interface GPS{
    void navigate();
}
interface MusicPlayer{
    void playMusic();
}
class CarImpl implements GPS,MusicPlayer{
    public void navigate(){
        System.out.println("GPS Navigation started");
    }
    public void playMusic(){
        System.out.println("Music Started");
    }
}
class InterfaceProgram{
    public static void main(String[] args){
        CarImpl obj = new CarImpl();
        obj.navigate();
        obj.playMusic();
    }
}