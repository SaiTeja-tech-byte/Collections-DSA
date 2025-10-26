import java.util.ArrayDeque;
import java.util.ArrayList;

public class maxElement {
    public static void main(String[] args) {
        int arr[]={1, 3, -1, -3, 5, 3, 6, 7};
        int k=3;
        ArrayList<Integer> result=new ArrayList<>();
        ArrayDeque<Integer> deque=new ArrayDeque<>();
//remove first element if window is fill
        for (int i = 0; i < arr.length; i++) {
            while(!deque.isEmpty()&&deque.peekFirst()<=i-k){
                deque.pollFirst();
            }
//remove last value if arr[i] is grater than last index value
        while(!deque.isEmpty()&&arr[deque.peekLast()]<arr[i]){
            deque.pollLast();
        }            

        deque.offerLast(i);
// Record max when  window is complete
        if (i >= k - 1) {
            result.add(arr[deque.peekFirst()]);
        }
        }
        //print result
       for (Integer max : result) {
            System.out.print(max + " ");
       }
    }
}
