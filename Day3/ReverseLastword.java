class ReverseLastword {
    public static void main(String args[]) {

        String s = "I love Java";
        int n = s.length();

        int i;

        // Step 1: find last space position
        for (i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == ' ') {
                break;
            }
        }

        // Step 2: print first part
        for (int j = 0; j <= i; j++) {
            System.out.print(s.charAt(j));
        }

        // Step 3: reverse last word
        for (int j = n - 1; j > i; j--) {
            System.out.print(s.charAt(j));
        }
    }
}