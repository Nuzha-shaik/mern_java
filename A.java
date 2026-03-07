import java.util.*;

class A
{
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a size");

        int n = s.nextInt(); 
       System.out.println("Enter a taget");
         
        int t = s.nextInt();   
        System.out.println("Enter array elements");

        int arr[] = new int[n];

        for(int i=0;i<n;i++)
        {
            arr[i] = s.nextInt();
        }

        boolean found = false;

        for(int i=0;i<n;i++)
        {
            int sum = 0;   

            for(int j=i;j<n;j++)
            {
                sum = sum + arr[j];

                if(sum == t)
                {
                    found = true;
                    break;
                }
            }
        }

        System.out.println(found);
    }
}