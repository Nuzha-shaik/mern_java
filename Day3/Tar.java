import java.util.*;
class Tar
{
    public static void main(String[] args)
    {
        Scanner s=new Scanner(System.in);
        String r1=s.nextLine();
        String r2=s.nextLine();
        String r3=s.nextLine();
        StringBuilder sb=new StringBuilder(r1);
        int index=r1.indexOf(r2);
        System.out.println(index);
        while(index!=-1)
        {
            sb.replace(index,index+r2.length(),r3);
            System.out.println(sb);
            index=sb.indexOf(r2,index+r3.length());
            System.out.println(index);
        }
        System.out.println(sb.toString());
        
    }
}