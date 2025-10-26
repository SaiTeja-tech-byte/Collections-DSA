public class subArrayDivision {
    //summ of elements==superSum
    public static void main(String[] args) {
        int arr[]={1,2,3};
        int superSum=3;
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            int sum=0;
             
            for (int j = i; j < arr.length; j++) {
                sum+=arr[j];
                if(sum==superSum){
                    count++;
                }
               
            }
             
        }
        System.out.println(count);
    }
}
