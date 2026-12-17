package Advanced_Java;
abstract class car{
    public void start(){
        System.out.println("Car is starting");
    }
    public abstract void drive();
    public abstract void music();
    public void stop(){
        System.out.println("Car is stopping");
    }

}
abstract class WagonR extends car{
    public void drive(){
        System.out.println("WagonR is driving");
    }
}

class UpdatedWagonR extends WagonR{
    public void music(){
        System.out.println("WagonR is playing music");
    }
}

public class Abstract {
    public static void main(String[] args) {
        UpdatedWagonR w = new UpdatedWagonR();
        w.start();
        w.drive();
        w.music();
        w.stop();
    }
}
