import java.util.*;

class Ins {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);

        String str1 = s.nextLine();
        String str2 = s.nextLine();

        StringBuilder sb = new StringBuilder(str1);

        sb.insert(5,str2);

        System.out.println(sb.toString());
    }
}