
package LIST;

import java.util.*;

public class SortByLastDigit {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(305, 998, 774, 236, 889));

        // Sort based on last digit (units place)
        numbers.sort(Comparator.comparingInt(n -> n % 10));

        // Output the sorted list
        System.out.println("Sorted by last digit: " + numbers);
    }
}
