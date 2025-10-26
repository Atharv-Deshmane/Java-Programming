interface Demo
{
    int no = 11 ;                 // public and abstract
    void display();               // public abstract
}
class Hello implements Demo
{
      public void display()
      {
        System.out.println("inside display");
      }
}

class Interfacedemo3
{
    public static void main(String A[])
    {
        System.out.println("demo.no");                 // no is static and final
       // Demo.no =12;                                    // no is final
        Hello hobj = new Hello();       
        hobj.display();
    }

}