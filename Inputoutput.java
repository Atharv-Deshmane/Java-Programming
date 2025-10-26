import java.util.Scanner;
class Inputoutput
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int no1 = 0;
        int no2 = 0;
        int Ans = 0;
        System.out.println("enter first number:");
        no1 = sobj.nextInt();

        System.out.println("enter second number:");
        no2 = sobj.nextInt();

        Ans = no1 + no2;

        System.out.println("addition is:"+Ans);

    }
}