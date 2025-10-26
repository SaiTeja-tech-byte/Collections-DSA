import java.util.*;
public class transformArray1 {

    public static int[] transform(int nums[]){
        int[] list= new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]%2==0){
                list[i]=0;
            }
            else{
                list[i]=1;
            }
            
        }
       Arrays.sort(list);
        return list;
    }
    public static void main(String[] args) {
        int nums[]={4,3,2,1};
        int[] result=transform(nums);
        System.out.println(Arrays.toString(result));
    }
}
