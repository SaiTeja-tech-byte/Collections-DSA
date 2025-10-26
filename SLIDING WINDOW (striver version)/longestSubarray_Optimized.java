import java.util.*;
public class longestSubarray_Optimized {
    public static void main(String[] args) {
        int nums[]={1, 2, 3, 1, 1, 1, 1, 2};
        int k=6;
        int result=optimized(nums,k);
        System.out.println(result);
    }
    public static int optimized(int nums[],int k){
        int sum=0;
        int count=0;
        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        for (int num : nums) {
            sum+=num;
            if(map.containsKey(sum-k)){
                count+=map.get(sum-k);
            }
             map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return count;
    
    }
}
