@FunctionalInterface
interface MyFunctionalInterface {
    void myMethod();
}
public class functionalInterface {
    public static void main(String[] args) {
        MyFunctionalInterface obj = new MyFunctionalInterface() {
            @Override
            public void myMethod() {
                System.out.println("In my Method of anonymous inner class");
            }
        };
        obj.myMethod();
    }

    
}
