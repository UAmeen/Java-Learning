package Advanced_Java;
class OuterClass {
    private int outerVariable = 10;
    class InnerClass1 {
        public void display() {
            System.out.println("Outer Variable: " + outerVariable);
        }
    }

}
class OuterClass2 extends InnerClass {
    int outerVariable = 20;
    public void show(){
        System.out.println("Outer Variable: " + outerVariable);
        
    }
    class InnerClass2 extends OuterClass {
        public void display() {
            System.out.println("Outer Variable: " + outerVariable1);
        }
    }
}
public class InnerClass {
    int outerVariable1 = 40;
    public static void main(String[] args) {
        OuterClass outer = new OuterClass();
        OuterClass.InnerClass1 inner1 = outer.new InnerClass1();
        inner1.display();
        OuterClass2 outer2 = new OuterClass2();
        outer2.show();
        OuterClass2.InnerClass2 Inner2 = outer2.new InnerClass2();
        Inner2.display();
    }
}
