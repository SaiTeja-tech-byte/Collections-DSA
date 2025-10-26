import java.util.*;
public class transformArray {

    public static List<Integer> transform(int arr[]){
        List<Integer> list=new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2==0){
                list.add(0);
            }
            else{
                list.add(1);
            }
            
        }
        Collections.sort(list);
        return list;
    }
    public static void main(String[] args) {
        int arr[]={4,3,2,1};
        List<Integer> result=transform(arr);
        System.out.println(result);
    }
}
