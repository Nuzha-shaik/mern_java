import java.util.*;

class A
{
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter first string");
        String str1 = s.nextLine();

        System.out.println("Enter second string");
        String str2 = s.nextLine();

        if(str1.contains(str2))
        {
            System.out.println("True");
        }
        else
        {
            System.out.println("False");
        }
    }
}