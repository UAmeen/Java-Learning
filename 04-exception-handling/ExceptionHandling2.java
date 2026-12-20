
public class ExceptionHandling2 {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int c = a / b;
            System.out.println("Result: " + c);
            int[] arr = new int[5];
            String str = null;
            System.out.println(arr[10]);
            System.out.println(str.length());
        } catch (ArithmeticException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } 
            catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }
        finally {
            System.out.println("Finally block executed");
        }
        System.out.println("Program continues after exception handling");
    }
    
}
