import java.util.HashMap;
import java.util.Map;

public class leetcode {
    public static int longest(int[] nums, int k) {
    Map<Integer, Integer> freq = new HashMap<>();
    int left = 0, maxFreq = 0, maxLen = 0;

    for (int right = 0; right < nums.length; right++) {
        int curr = nums[right];
        freq.put(curr, freq.getOrDefault(curr, 0) + 1);

        maxFreq = Math.max(maxFreq, freq.get(curr));

        int windowSize = right - left + 1;

        if (windowSize - maxFreq > k) {
            int leftNum = nums[left];
            freq.put(leftNum, freq.get(leftNum) - 1);
            left++;
        }

        maxLen = Math.max(maxLen, right - left + 1);
    }

    return maxLen;
}
public static void main(String[] args) {
    int nums[]={1,3,2,3,1,3};
    int k=3;
    int result=longest(nums,k);
    System.out.println(result);
}

}
