class Animal
{
   void speak(){
    System.out.println("Animal makes a sound");
   }
}

class Dog extends Animal
{
    void speak()
    {
        super.speak();
        System.out.println("Dog Barks");
    }
}

class Main2
{
    public static void main(String args[])
    {
        Dog d = new Dog();
        d.speak();
     
    }
}