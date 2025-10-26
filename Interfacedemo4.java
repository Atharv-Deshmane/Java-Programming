interface A
{
    void fun();
}
interface b
{
    void gun();
}    
class Hello implements A , b                      // multiple inheritance
{
      public void display()
      {
            public void fun()
            {
                System.System.out.println("inside fun");
            } 
            public void gun()
            {
                System.System.out.println("inside gun");
            }
      }
}



class Interfacedemo4
{
    public static void main(String A[])
    {
       Demo dobj = new Hello();
       dobj.fun();
    }

}