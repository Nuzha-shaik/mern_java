class A
{
    void method(int i)
    {
        i = 10;   
        System.out.println("A method with int: " + i);
    }
    void method(double d)
    {
        System.out.println("B method with double: " + d);   
        }
}

class B extends A
{ 
    @Override
    void method(int i)
    {
        System.out.println("B method with double: " + i);
    }
}

class Main3
{
    public static void main(String args[])
    {
        A ob = new A();
        ob.method(5);

        B ob2 = new B();
        ob2.method(3.5);
    }
}