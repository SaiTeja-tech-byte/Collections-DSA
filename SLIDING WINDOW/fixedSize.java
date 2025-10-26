

public class fixedSize {
    public static void main(String[] args) {
        int arr[]={2,1,5,1,3,2};
        int key=3;
        int sum1=0;
        for (int i = 0; i < key; i++) {
            sum1+=arr[i];
        }
        int windowSum = sum1;
        for (int right = key; right < arr.length; right++) {
        windowSum+=arr[right]-arr[right-key];
    //  sum+=right-left 
          sum1=Math.max(sum1,windowSum);
        }
        System.out.println(sum1);

    }
}
