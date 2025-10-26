package HashMap;
import java.util.*;
public class groupingAnagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter words separated by space:");
        String[] words = sc.nextLine().split(" ");

        Map<String, List<String>> map = new HashMap<>();

        for (String word : words) {
            char[] ch = word.toCharArray();
            Arrays.sort(ch);
            String key = new String(ch);

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(word);
        }

        System.out.println("Grouped Anagrams:");
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            System.out.println(entry.getValue());
        }

        sc.close();
    }
}
