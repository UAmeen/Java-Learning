@FunctionalInterface
interface computer{
    void code(int i);
}
public class LambdaExp {
    public static void main(String[] args) {
        computer com = i -> System.out.println("Coding.. : Faster : " + i);
        com.code(10);
    }
    
}
