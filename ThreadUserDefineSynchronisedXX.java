
class TablePrinter
{
    synchronized public void TablePrinter( int n )
    {
        int i = 0 ;
        for(i = 10 ; i<= 10 ; i++)
        {
            System.out.println("Name :"+Thread.currentThread().getName()+":"+n*1);
        }

    }
}
class Demo extends Thread
{
    public TablePrinter tobj;
    public int no ;
    public Demo( TablePrinter t , int n , String name) 
    {
        tobj = t;
        no = n ;
        setName(name);

    }
    public void run()
    {
        tobj.PrintTable(no);
    }
}
class ThreadUserDefineSynchronisedXX
{
    public static void main(String A[]) 
    {
       TablePrinter obj = new TablePrinter();
       
       Demo dobj1 = new Demo (obj , 4 , "First");
       Demo dobj2 = new Demo(obj , 5 , "Second");

       dobj1.start();
       dobj2.start();
       try
       {
        dobj1.join();
        dobj2.join();
       }
       catch(InterruptedException iobj)
       {

       }
       
    }
}   