class Demo
{
    public int ino1;
    public int ino2;

    public Demo()
    {
        System.out.println("inside default constructor");
    }

    public Demo(int i , int j)
    {
        System.out.println("inside default constructor");
    }
    protected void finalize()   // ~demo()
    {
        System.out.println("inside finalize");
    }

}
class Constructordestructor
{
    public static void main(String arr[]) 
    {
       Demo dobj1 = new Demo();  

       Demo dobj2 = new Demo(11,21);

       dobj1 = null;
       dobj2 = null;

       System.gc();

       System.out.println("end of main");

    }

    
}
    