import java.util.HashMap;
import java.util.Map;

public class distinctWindow {
    public static void main(String[] args) {
         int[] arr = {2,3,2,4,4,4,2,4,8,1,3,1,2,2,6};
         int key = 3;
        Map<Integer,Integer> window=new HashMap<>();
        for (int i = 0; i <key; i++) {
             window.put(arr[i],window.getOrDefault(arr[i],0)+1);
        }
        System.out.println(window.size());
        int out=0;
       for (int i = key; i < arr.length; i++) {
               out=arr[i-key];
               window.put(out,window.getOrDefault(out,0)-1);
               if(window.get(out)==0){
                window.remove(out);
               }

               int in=arr[i];       
        window.put(in,window.getOrDefault(in,0)+1);


       
        System.out.println(window.size());
       }
       
    }
}
