import java.util.*;
class Person
{
    private int age;
    public void setAge(int a)
    {
        if(a>=0)
        age=a;
    
    }
    public void getAge()
    {
        System.out.println(age);

    }
}
class Main4
{
    public static void main(String args[])
    {
       Scanner s=new Scanner(System.in);
       Person p=new Person();
       p.setAge(25);
       p.setAge(-5);
       p.getAge();
    }
}