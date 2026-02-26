import java.util.*;

class Del {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        String str = s.nextLine();
        String vowels="aeiouAEIOU";

        StringBuilder sb = new StringBuilder(str);

        for (int i = 0; i < sb.length(); i++) {
            char ch = sb.charAt(i);

            // if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
            //     ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {

            //     sb.deleteCharAt(i);
                
            // }
            if(vowels.indexOf(ch)!=-1)
            {
                sb.deleteCharAt(i);
            }
        }

        System.out.println(sb.toString());
    }
}