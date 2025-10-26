package LIST;

import java.util.ArrayList;
import java.util.Arrays;

import java.util.Collections;
import java.util.Scanner;

public class minMax {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int max=0;
        int min=0;
        ArrayList<Integer> values=new ArrayList<>(Arrays.asList(1,2,3,4,3,5,12));
    max=Collections.max(values);
    min=Collections.min(values);
        System.out.println(max);
        System.out.println(min);
        
        sc.close();
    }
}





//  if (numbers.isEmpty()) {
//             System.out.println("List is empty.");
//         } else {
//             // Sort the ArrayList
//             Collections.sort(numbers);

//             // Minimum is first, Maximum is last
//             int min = numbers.get(0);
//             int max = numbers.get(numbers.size() - 1);

//             System.out.println("Sorted List: " + numbers);
//             System.out.println("Minimum value: " + min);
//             System.out.println("Maximum value: " + max);