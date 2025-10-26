class Demo extends Thread
{
    public void run()
    {
        System.out.println("inside run method of :"+Thread.currentThread().getName());
    }
}
class ThreadUserDefineJoinSerialAlive
{
    public static void main(String A[]) 
    {
        System.out.println("inside main thread");

       Demo dobj1 = new Demo();
       Demo dobj2 = new Demo();

       dobj1.setName("first");
       dobj2.setName("second");

       try
       {

        dobj1.start();
        System.out.println("is first thread alive ? :"+dobj1.isAlive());
        dobj1.join();
        System.out.println("end of first thread");
        System.out.println("is first thread alive ? :"+dobj1.isAlive());
        dobj2.start();
        dobj2.join();
        System.out.println("end of second thread");
        
       }     
       catch(InterruptedException iobj)
       {

       }
       System.out.println("end of main thread");
    }
}