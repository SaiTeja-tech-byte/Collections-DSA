import java.util.HashMap;
import java.util.Map;

public class NumberOfSubstringsContainingAllThreeCharacters {
    public static int numberOfSubstrings(String s) {
        int left = 0, count = 0;
        Map<Character, Integer> map = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            map.put(rightChar, map.getOrDefault(rightChar, 0) + 1);

            while (map.containsKey('a') && map.containsKey('b') && map.containsKey('c')) {
                // all substrings starting at `left` and ending at or after `right` are valid
                count += s.length() - right;

                // shrink the window
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                left++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
       
        String s = "abcabc";
        int result=numberOfSubstrings(s);
        System.out.println(result);  // Output: 10
    }
}
