package leetcode;

public class waterContainer11 {
    public static void main(String[] args) {
         int arr[]={1,8,6,2,5,4,8,3,7};
    int result=waterCapacity(arr);
    System.out.println(result);
    }
    public static int waterCapacity(int arr[]){
        int left=0;
        int right=arr.length-1;
        int max=0;
        while(left<right){
            int area=(right-left)*Math.min(arr[left],arr[right]);
            max=Math.max(max,area);
            if (arr[left] < arr[right]) {
                left++;
            } else {
                right--;
            }
        }
        return max;

    }
   

}
