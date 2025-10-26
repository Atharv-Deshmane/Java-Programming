interface A
{
    void fun();
}
interface B
{
    void  fun();
}    
class Hello implements A,B                 // multiple inheritance
{
      public void display()
      {
           
      }
}



class Interfacedemo5
{
    public static void main(String A[])
    {
       Demo dobj = new Hello();
       dobj.fun();
    }

}