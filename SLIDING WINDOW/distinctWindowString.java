import java.util.HashMap;
import java.util.Map;
//import java.util.*;
public class distinctWindowString {
    public static void main(String[] args) {
         String text="bacaabbabc";
         char arr[]=text.toCharArray();
         int key = 3;
        Map<Character,Integer> window=new HashMap<>();
        for (int i = 0; i <key; i++) {
             window.put(arr[i],window.getOrDefault(arr[i],0)+1);
        }
        System.out.println(window.size());
        char out=0;
       for (int i = key; i < arr.length; i++) {
               out=arr[i-key];
                window.put(out, window.getOrDefault(out,0) - 1);
               if(window.get(out)==0){
                window.remove(out);
               }

               char in=arr[i];       
        window.put(in,window.getOrDefault(in,0)+1);


       
        System.out.println(window.size());
       }
       
    }
}
