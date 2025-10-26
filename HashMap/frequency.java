package HashMap;
import java.util.*;
//import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
public class frequency {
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
        int max=arr[0];
        int count=0;
        for(Map.Entry<Integer,Integer> entry: values.entrySet()){

          //  System.out.println(entry.getKey()+":"+entry.getValue());
          
          if (entry.getValue()>count) {
            max=entry.getKey();
            count=entry.getValue();

            System.out.println(max);
          }


        }
       //5 System.out.println(values); 
        sc.close();
    }
}
