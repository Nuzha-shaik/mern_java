class Factors
{
    int fa(int num)
    {
        int factors = 0;

        for(int i = 1; i <= num; i++)
        {
            if(num % i == 0)
            {
                factors++;
            }
        }

        return factors;
    }

    public static void main(String args[])
    {
        Factors ob = new Factors();
        int result = ob.fa(10);
        System.out.println("Number of factors = " + result);
    }
}
/*
class Factors
{
    int fa(int num, int i)
    {
        if(i > num)
        {
            return 0;
        }

        if(num % i == 0)
        {
            return 1 + fa(num, i + 1);
        }
        else
        {
            return fa(num, i + 1);
        }
    }

    public static void main(String args[])
    {
        Factors ob = new Factors();
        System.out.println("Number of factors = " + ob.fa(10,1));
    }
}
*/