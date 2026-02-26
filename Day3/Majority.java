import java.util.*;

class Majority {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter an array");

        int arr[] = new int[7];

        // input
        for (int i = 0; i < arr.length; i++) {
            arr[i] = s.nextInt();
        }

        // sort array (only once)
        Arrays.sort(arr);

        int n = arr.length;
        int candidate = arr[n / 2]; // possible majority
        int count = 0;

        // count frequency
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == candidate) {
                count++;
            }
        }

        // check majority
        if (count > n / 2) {
            System.out.println("Majority element = " + candidate);
        } else {
            System.out.println("No majority element");
        }
    }
}