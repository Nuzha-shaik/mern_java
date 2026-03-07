class Natu
{
    int Naturalnum(int num)
    {
        if(num == 0)
        {
            return 0;
        }

        return num + Naturalnum(num-1);
    }

    public static void main(String args[])
    {
        Natu ob = new Natu();
        System.out.println("Sum = " + ob.Naturalnum(10));
    }
}