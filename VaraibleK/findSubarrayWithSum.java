package VaraibleK;
import java.util.HashMap;
import java.util.Map;

public class findSubarrayWithSum {

    public static void main(String[] args) {
        int[] arr = {2, 12, -2, -20, 10};
        int targetSum = -10;

        Map<Integer, Integer> prefixSumIndices = new HashMap<>();
        prefixSumIndices.put(0, -1);  // For subarrays starting at index 0

        int prefixSum = 0;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];

            if (prefixSumIndices.containsKey(prefixSum - targetSum)) {
                int start = prefixSumIndices.get(prefixSum - targetSum) + 1;
                int end = i;

                System.out.print("Subarray found from index " + start + " to " + end + ": ");
                for (int j = start; j <= end; j++) {
                    System.out.print(arr[j] + " ");
                }
                System.out.println();
                return;  // Found the first occurrence, so exit
            }

            prefixSumIndices.putIfAbsent(prefixSum, i);
        }

        System.out.println("No subarray found with sum " + targetSum);
    }
}
