import java.util.*;

class Stb {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= n; i++) {   // start from 1
            sb.append(i);
        }

        System.out.println(sb.toString());
    }
}