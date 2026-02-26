class A
{
    A()
    {
        System.out.println("A");
    }
   
}
class B extends A
{
    int a=10;
    B()
    {
        this(10);
    }
    B (int i)
  {
    super();
    System.out.println("B");

  }
}
class Main5
{
    public static void main(String args[])
    {
           B ob=new B();
        

    }
}
