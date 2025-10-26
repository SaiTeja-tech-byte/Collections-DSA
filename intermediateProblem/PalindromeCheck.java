package intermediateProblem;
import java.util.*;

public class PalindromeCheck {
    // Function to check if array can be rearranged into palindrome
    public static int canFormPalindrome(int n, int[] arr) {
        // Step 1: reduce all elements to mod 2
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int val = arr[i] % 2;
            freq.put(val, freq.getOrDefault(val, 0) + 1);
        }

        // Step 2: check palindrome condition
        int oddCounts = 0;
        for (int count : freq.values()) {
            if (count % 2 != 0) {
                oddCounts++;
            }
        }

        if (n % 2 == 0) {
            // Even length: all counts must be even
            return (oddCounts == 0) ? 1 : 0;
        } else {
            // Odd length: at most one odd count
            return (oddCounts <= 1) ? 1 : 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Number of test cases
        int t = sc.nextInt();

        // Process each test case
        for (int test = 0; test < t; test++) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.println(canFormPalindrome(n, arr));
        }

        sc.close();
    }
}
