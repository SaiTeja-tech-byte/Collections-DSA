import java.util.ArrayDeque;
import java.util.ArrayList;

public class minElement {
    public static void main(String[] args) {
        int arr[]={1, 3, -1, -3, 5, 3, 6, 7};
        int k=3;
        ArrayList<Integer> result=new ArrayList<>();
        ArrayDeque<Integer> deque=new ArrayDeque<>();

        for (int i = 0; i < arr.length; i++) {
            while(!deque.isEmpty()&&deque.peekFirst()<=i-k){
                deque.pollFirst();
            }

        while(!deque.isEmpty()&&arr[deque.peekLast()]>arr[i]){
            deque.pollLast();
        }            

        deque.offerLast(i);
// Record min when  window is complete
        if (i >= k - 1) {
            result.add(arr[deque.peekFirst()]);
        }
        }
        //print result
       for (Integer min : result) {
            System.out.print(min + " ");
       }
    }
}
