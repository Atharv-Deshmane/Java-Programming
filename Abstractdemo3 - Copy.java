abstract  class Base
{
 public int i ,j;
 public int addition( int a , int b)
 {
    return a + b ;
}
abstract public int subtraction (int a , int b);


}
class Derived extends Base                  // Error
{
     public int subtraction (int a , int b)
     {
        return a - b ;
     }
     public int multiplication (int a , int b)
     {
        return a * b ;
     }


   
}
class Abstractdemo3
{
    public static void main(String A[])
    {
        Base bp = new Derived();      // up casting

        int iret = 0;
        iret = bp.addition(11,10);
        System.out.println("iret");
        iret = bp.subtraction(11,10);
         System.out.println("iret");
          // iret = bp.multiplication(11,10);             // error
       
        
    }
}