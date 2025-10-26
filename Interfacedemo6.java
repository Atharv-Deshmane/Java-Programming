interface A
{
    void fun();
}
interface B
{
    void  fun();
}    
class Demo implements A,B                 // multiple inheritance
{
      
            public void fun()
            {
                System.out.println("inside fun");
            } 
            public void gun()
            {
                System.out.println("inside gun");
            }
      
}



class Interfacedemo6
{
    public static void main(String A[])
    {
       Demo dobj = new Demo();
       dobj.fun();
    }

}