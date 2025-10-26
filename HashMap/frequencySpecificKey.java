package HashMap;
import java.util.*;
//import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
public class frequencySpecificKey {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Size:");
        int size =sc.nextInt();
        int arr[]=new int[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        Map<Integer,Integer> values=new HashMap<>();
        for (int freq : arr) {
            values.put(freq,values.getOrDefault(freq,0)+1);
        }
       System.out.println("Enter a specific Element to check its Frequency:");
       int key=sc.nextInt();
       int value=values.getOrDefault(key,0 );
        System.out.println(key+":"+value); 
        sc.close();
    }
}
