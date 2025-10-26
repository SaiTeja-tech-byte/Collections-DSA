package leetcode;

import java.util.*;
class twoSum {
    public static int[] twoSums(int[] nums, int target) {
        HashMap<Integer,Integer> myMap=new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
           int  compliment=target-nums[i];
           if(myMap.containsKey(compliment)){
            return new int[]{myMap.get(compliment),i};
           }
           myMap.put(nums[i],i);
        }
        return new int[] {};
    }
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = twoSums(nums, target);
        System.out.println(Arrays.toString(result)); // Output: [0, 1]
    }
    
}