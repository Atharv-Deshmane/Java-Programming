import java.util.Scanner;

class Dyanamic
{
    public static void main(String A[]) 
    {
       Scanner sobj = new Scanner(System.in);
        int length = 0;
       System.out.println("enter the number of elements:");
       length = sobj.nextInt(length);
        
       A = new int[length];

       if(A == null)
       {
        System.err.println("unable to allocate the memory:");

       }
       else
       {
        System.err.println("memory gets succesfully allocated:");
       }
    

    }
}