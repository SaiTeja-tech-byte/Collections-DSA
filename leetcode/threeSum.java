package leetcode;
import java.util.*;
public class threeSum {
    public static List<List<Integer>> threesum(int nums[]){
        Set<List<Integer>> list=new HashSet<>();
        for (int i = 0; i < nums.length-1; i++) {
            Set<Integer> newSet=new HashSet<>();
                for (int j = i+1; j < nums.length; j++) {
                int third=-(nums[i]+nums[j]);
                if(newSet.contains(third)){
                    List<Integer> triplet=Arrays.asList(nums[i],nums[j],third);
                    Collections.sort(triplet);
                    list.add(triplet);
                }
                newSet.add(nums[j]);
            }
        }
        return new ArrayList<>(list);
    }
    public static void main(String[] args) {
        int []nums={-1,0,1,2,-1,-4};
        List<List<Integer>> result=threesum(nums);
        System.out.println(result);
    }
}
