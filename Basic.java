class Basic
{
    void rec(int num)
    {
        if(num>10)
        {
            return;
        }
       
        rec(num+1);
         System.out.println(num);
    }
    public static void main(String args[])
    {
    Basic ob=new Basic();
    ob.rec(1);
    }
}