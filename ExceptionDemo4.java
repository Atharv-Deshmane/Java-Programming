import java.util.*;
class ExceptionDemo4
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int ino1 = 0 ;
        int ino2 = 0 ;
        int ians = 0 ;
        System.out.println("Enter first number :");
        ino1 = sobj.nextInt();

        System.out.println("Enter second number :");
        ino2 = sobj.nextInt();
        try
        {
            System.out.println("inside try block");
            ians = ino1 / ino2 ;
        }
        catch(ArithmeticException aobj)
        {
            System.out.println("inside catch block");
            System.out.println("aobj");
        }

        

        System.out.println("Division is :"+ians);
        
    }
}