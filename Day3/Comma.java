import java.util.*;

class Comma {
    public static void main(String args[]) {

        Scanner s = new Scanner(System.in);

        int n = s.nextInt();   // number of words
        s.nextLine();          // clear buffer

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {

            String word = s.nextLine();  // read each word
            sb.append(word);

            if (i != n - 1) {
                sb.append(",");
            }
        }

        System.out.println(sb.toString());
    }
}