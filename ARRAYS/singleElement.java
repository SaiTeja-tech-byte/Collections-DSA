package ARRAYS;
import java.util.*;

public class singleElement {
   static int single(int arr[]){
    Map<Integer,Integer> map=new HashMap<>();
    for (int i = 0; i < arr.length; i++) {
        map.put(arr[i],map.getOrDefault((arr[i]) ,0)+1);
    }
    for(int key:map.keySet()){
      if(map.get(key)==1){
         return key;
                  }
    }
    return -1;
   } 
   public static void main(String[] args) {
    int arr[]={1,1,2,3,3,4,4,5,5};
    int result =single(arr);
    System.out.println(result);
   }
}
