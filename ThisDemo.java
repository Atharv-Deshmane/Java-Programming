class Demo
{
    public int i ;
    public static int j ;
    
    static 
    {
        j = 21 ;
    }
    public Demo()
    {
        System.out.println("inside default");
        this.i = 11 ;                                          // first use

    }
    public Demo(int a)
    {
        this();                                                // second use
        System.out.println("inside parametrized ");
    }
    public  void display()
    {
        System.out.println("inside diplay "+this.i);           // third use

        
    }
}
class ThisDemo
{
    public static void main(String a[])
    {
        Demo dobj = new Demo(51);
        dobj.display();
    }
}