interface computer{
    void code();
}

class desktop implements computer{
    public void code() {
        System.out.println("Coding.. : Faster");
    }
}
class Laptop implements computer{
    public void code() {
        System.out.println("Coding.. : Slower");
    }
}
class Developer {
    public void devApp(computer comp) {
        System.out.println("Developing..");
        comp.code();
    }
}

public class Interfaces2 {
    public static void main(String[] args) {
        computer lap1 = new Laptop();
        computer desk1 = new desktop();
       Developer ameen1 = new Developer(){
        @Override
        public void devApp(computer Lap1) {
            System.out.println("Developing...");
            Lap1.code();
        }
    };
    
    ameen1.devApp(lap1);
    ameen1.devApp(desk1);
    }
    
}
