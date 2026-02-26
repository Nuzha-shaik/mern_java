import java.util.*;

class TwoDArray {
    public static void main(String args[]) {

        Scanner s = new Scanner(System.in);

        int new_arr[][] = new int[3][];

        // input different sizes for each row
        for (int i = 0; i < new_arr.length; i++) {
            int value = s.nextInt();
            new_arr[i] = new int[value];
        }

        // print column size of each row
        System.out.println(new_arr[0].length);
        System.out.println(new_arr[1].length);
        System.out.println(new_arr[2].length);
    }
}
