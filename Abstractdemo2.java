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
    
   
}
class Abstractdemo2
{
    public static void main(String A[])
    {
        Base bp = new Base();     // error

       
        
    }
}