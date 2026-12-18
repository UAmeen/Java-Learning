interface A{
    int a = 10;
        void show();
        void display();
}
interface B{
    void run();
}
interface C extends A, B{
    void print();
}
abstract class D implements C{
    public void show(){
        System.out.println("In show method of abstract class");
    }
    public void run(){
        System.out.println("In run method of abstract class");
    }
    public void print(){
        System.out.println("In print method of abstract class");
    }

}


public class Interfaces {
    public static void main(String[] args) {
        A obj = new D() {
            @Override
            public void display() {
                System.out.println("In display method of anonymous inner class");
            }
        };
        obj.show();
        obj.display();
        System.out.println(obj.a);
    }
}
