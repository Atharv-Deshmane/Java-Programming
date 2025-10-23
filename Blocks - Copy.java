
class Demo
{
    public int i ;
    static public int j ;

    static
    
    {
        System.out.println("inside static block");
        j = 11;
    }
    public Demo()
    {
        
         System.out.println("insie the constructor");
        this.i = 11 ;

    }
}   
class Blocks
{
    public static void main(String A[])
    {
        System.out.println("inside main");
        Demo dobj1 = new Demo();
        Demo dobj2 = new Demo();
        Demo dobj3 = new Demo();
        Demo dobj4 = new Demo();



    }
}