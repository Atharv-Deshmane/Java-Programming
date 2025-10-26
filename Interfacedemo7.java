interface A
{
    int no = 11;
    void fun();
}
interface B
{
    int no = 22 ;
    void  fun();
}    
class Demo implements A,B                 // multiple inheritance
{
      
            public void fun()
            {
                System.out.println("inside fun");
            } 
           
      
}



class Interfacedemo7
{
    public static void main(String A[])
    {
       Demo dobj = new Demo();
       dobj.fun();

    }

}