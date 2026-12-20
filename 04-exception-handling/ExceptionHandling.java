//exception extends throwable class and it has one more branch error
//exception class is used to handle the exception in java
//it is used to keep the program running even after the exception occurs
public class ExceptionHandling {
    public static void main(String[] args) {
        // Example of exception handling
        try{
            int a = 10;
            int b =0;
            int c = a/b;
            System.out.println("Result: " + c);
        }
        catch(ArithmeticException e){
            System.out.println("Exception occurred: " + e.getMessage());
        }
        finally{
            System.out.println("Finally block executed");
        }
        System.out.println("Program continues after exception handling");
    }
}
