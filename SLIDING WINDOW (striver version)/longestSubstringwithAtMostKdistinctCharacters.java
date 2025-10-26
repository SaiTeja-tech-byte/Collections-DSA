import java.util.*;
class Solution {
    public static int lengthOfLongestSubstringKDistinct(String s, int k) {
        int left = 0, maxLen = 0;
        Map<Character, Integer> map = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            map.put(rightChar, map.getOrDefault(rightChar, 0) + 1);

            if (map.size() > k) {
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                left++; // ✅ always shrink
            }

            if (map.size() <= k) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
        }

        return maxLen;
    }
    public static void main(String[] args) {
        String s = "eceba";
        int k=2;
        int result=lengthOfLongestSubstringKDistinct(s, k);
        System.out.println(result);
    }
}
