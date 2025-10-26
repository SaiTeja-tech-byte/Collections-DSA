public class longestSubarray {
    public static void main(String[] args) {
        int arr[]={2,5,1,10,10};
        int k=14;
        int result=longest(arr, k);
        System.out.println(result);
    }
    public static int longest(int arr[],int k){
        int sum=0;
        int maxlen=0;
        int left=0;
        for(int right =0;right<arr.length;right++){
             sum+=arr[right];
             while(sum>k){
                sum-=arr[left];
                left++;
             }
             maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}
//CAUTION : THIS ONLY WORK FOR POSITIVE NUMBER OF ARR ONLY !!....