package VaraibleK;

import java.util.HashMap;
import java.util.Map;

public class longestSubDivK {
    public static void main(String[] args) {
        int[] arr = {2, 7, 6, 1, 4, 5};
        int k = 3;

        Map<Integer, Integer> indecs = new HashMap<>();
        int maxLen = 0;
        int prefixSum = 0;

        indecs.put(0, -1); // Handle full subarray from start

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];
            int mod = (prefixSum) % k; // Normalize negative mod=((prefixSum % k) + k) % k;

            if (indecs.containsKey(mod)) {
                maxLen = Math.max(maxLen, i - indecs.get(mod));
            } else {
                indecs.put(mod, i); // Store only first occurrence
            }
        }

        System.out.println("Longest subarray length: " + maxLen);
    }
}
