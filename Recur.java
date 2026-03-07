class Recur {

    void factorial(int num, int fact)
    {
        if(num < 0)
        {
            return;
        }

        for(int i = 1; i <= num; i++)
        {
            fact = fact * i;
        }

        System.out.println(fact);
    }

    public static void main(String args[])
    {
        Recur ob = new Recur();
        ob.factorial(5, 1);
    }
}