import java.util.*;

public class AnagramCountMap {
    public static int countAnagrams(String txt, String pat) {
        int k = pat.length();
        int count = 0;

        Map<Character, Integer> patMap = new HashMap<>();
        Map<Character, Integer> winMap = new HashMap<>();

        // Frequency map of pattern
        for (char ch : pat.toCharArray()) {
            patMap.put(ch, patMap.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < txt.length(); i++) {
            char ch = txt.charAt(i);
            winMap.put(ch, winMap.getOrDefault(ch, 0) + 1);

            // Shrink window if size > k
            if (i >= k) {
                char toRemove = txt.charAt(i - k);
                winMap.put(toRemove, winMap.get(toRemove) - 1);
                if (winMap.get(toRemove) == 0) winMap.remove(toRemove);
            }

            // Compare maps
            if (i >= k - 1 && winMap.equals(patMap)) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println(countAnagrams("forxxorfxdofr", "for")); // Output: 3
    }
}
