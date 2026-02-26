import java.util.*;
class Pal
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String str=s.nextLine();
        StringBuilder sb=new StringBuilder(str);
        String rev=sb.reverse().toString();
       
        if(str.equals(rev))
        {
            
            System.out.println("Is a Palindrome");
        }
        else
        {
            System.out.println("Not a Palindrome");
        }
    }
}