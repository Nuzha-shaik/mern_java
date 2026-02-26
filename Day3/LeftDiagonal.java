import java.util.*;
class LeftDiagonal
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int arr[][]=new int[3][3];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                arr[i][j]=s.nextInt();
            }
        }
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i][i]+" ");
        }
    }
}
