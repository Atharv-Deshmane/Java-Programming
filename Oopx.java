class Arithematic
{
    public int ino1;
    public int ino2;

    public Arithematic()
    {
       this.ino1 = 0;
        this.ino2 = 0;
    }

    public Arithematic(int i , int j)
    {
        this.ino1 = i;
        this.ino2 = j;
    }
    public int Addition()
    {
        int ians = 0;
        ians = this.ino1 + this.ino2;
        return ians;
    } 
     public int Subtraction()
    {
        int ians = 0;
        ians = this.ino1 - this.ino2;
        return ians;
    } 

}
class Oopx
{
    public static void main(String arr[]) 
    {
        Arithematic aobj1 = new Arithematic(11,10);
        int iret = 0;

        iret = aobj1.Addition();
        System.out.println("Addition is :"+iret);

        iret = aobj1.Subtraction();
        System.out.println("Subtration is :"+iret);

    }

    
}
    