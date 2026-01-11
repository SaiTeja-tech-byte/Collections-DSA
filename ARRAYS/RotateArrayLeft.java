package ARRAYS;
import java.util.Arrays;

public class RotateArrayLeft {
    public static int[] rotateLeft(int[] arr, int k) {
        int n = arr.length;
        k = k % n; // handle if k > n

        reverse(arr, 0, k - 1);     // Step 1: reverse first k
        reverse(arr, k, n - 1);     // Step 2: reverse rest
        reverse(arr, 0, n - 1);     // Step 3: reverse whole array
        return arr;
    }

    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;

       rotateLeft(arr, k);
        System.out.println(Arrays.toString(arr));
    }
}
