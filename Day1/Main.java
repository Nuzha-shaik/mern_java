import java.util.*;

class Animal
{
    void speak()   
    {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal
{
    @Override
    void speak()   
    {
        System.out.println("Dog barks");
    }
}

class Main   
{
    public static void main(String args[])
    {
        Animal ob = new Animal();  
        ob.speak();
        Dog obj=new Dog();
        obj.speak();  
    }
}