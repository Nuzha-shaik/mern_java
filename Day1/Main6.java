class A
{
    int instanceVar=10;
    static void myMethod()
    {
        System.out.println(this.instanceVar);///instance cant acces in static
    }
}
class Main6
{
    public static void main(String args[])
    {
       A ob=new A();
       A.myMethod();

    }
}