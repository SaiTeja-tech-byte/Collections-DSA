public class trinoi1 {
    class Solution {
    public static boolean isTrionic(int[] nums) {
        int i=0;
        int j=1; 
        int n=nums.length;
        if(nums.length<3) return false;
        while(j<n&& nums[i]<nums[j]){    //up
             i++;
             j++;
        }
        if(i==0||j==n-1) return false;
v
        while(j<n&& nums[i]>nums[j]){    //down
             i++;
             j++;
        }
        if(j!=n)  return false;

        while(i+1<n&& nums[i]<nums[j]){
             i++;
             j++;
        }

        return j==n;
    }
    public static void main(String[] args) {
        int nums[]={6,8,2,5,9};
        boolean result=isTrionic(nums);
        System.out.println(result);
    }
}
}
//[1,3,5,4,2,6]