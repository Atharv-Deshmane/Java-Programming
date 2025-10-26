class Hello
{
    public int i ;
    public Hello(int no)
    {
        System.out.println("inside hello constructor");
        this.i = no + 1 ;
    }
    public void display()
    {
        System.out.println("inside hello display");
    }
}
class Demo extends Hello
{
    public int i ;
    
    public Demo(int a)
    {
        super(a);                                                                // first use
        System.out.println("inside demo constructor");
        this.i = a ;                                          

    }
    
    public void display()
    {
        int i = 0 ;
        System.out.println("inside diplay "+i);                     // 0 
        System.out.println("inside diplay "+this.i);                // 51
        System.out.println("inside diplay "+super.i);               // 52          // second use
        super.display();                                                          // third use
    }
}
class SuperDemo
{
    public static void main(String a[])
    {
        Demo dobj = new Demo(51);
        dobj.display();
    }
}