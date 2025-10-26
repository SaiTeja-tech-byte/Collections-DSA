import java.util.*;

public class maximaumEleInWndow {
    public static void main(String[] args) {
        int arr[] = {1, 3, 1, 2, 0, 5};
        int k = 3;
        List<Integer> result = maximum(arr, k);
        System.out.println(result);
    }

    public static List<Integer> maximum(int arr[], int k) {
        Deque<Integer> dq = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            // Remove elements out of the current window
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Remove elements smaller than current from the back
            while (!dq.isEmpty() && arr[dq.peekLast()] < arr[i]) {
                dq.pollLast();
            }

            dq.offer(i); // Add current index

            // Add maximum of current window to result
            if (i >= k - 1) {
                result.add(arr[dq.peekFirst()]);
            }
        }

        return result;
    }
}
