import java.util.Scanner;
public class ExceptionThrow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a;
            int b;
            System.out.println("Enter the value of a");
            a = sc.nextInt();
            System.out.println("Enter the Value of b :");
            b = sc.nextInt();
            float c;
        try{
            
            c = a/b;
            if(c==0){
                throw new ArithmeticException();
            }

        }
        catch(ArithmeticException e){
            if (a ==0){
                c =1/b;
                 System.out.println("Default value of b is executed");
            }   
            else {
                c =a/1;
                System.out.println("Default value of a is executed");
            }
            
            
            System.out.println("the value of c becomes : " + c);
        }
        catch(Exception e){
                System.out.println("Something went wrong :" + e);
        }
        finally{
            System.out.println("The program continues");    

        }

    }
}
