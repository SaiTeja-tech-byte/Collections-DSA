// Maximum Points You Can Obtain from Cards 
public class cards {
    
    public static void main(String[] args) {
       // int nums[]={6,2,3,4,7,2,1,7,1};
       // int k=4;

        int[] nums = {1, 2, 3, 4, 5, 6, 1};
        int k = 3;

        int result=cardsSum(nums,k);
        System.out.println(result);
    }
    public static int cardsSum(int []nums, int k){
        int lSum=0,rsum=0,maxSum=0;
        
        for (int i = 0; i < k; i++) {
            lSum+=nums[i];
        }
        maxSum=lSum;
         int rIndex=nums.length-1;
         for(int j=k-1;j>=0;j--){
           lSum=lSum-nums[j];
            rsum+=nums[rIndex];
            rIndex--;
            maxSum=Math.max(maxSum,lSum+rsum);
            
         }
        
        return maxSum;
    }
}
