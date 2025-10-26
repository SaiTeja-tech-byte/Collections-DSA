package LIST;
import java.util.*;
public class insertAtSpecificPosition{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the size of an Array:");
         int n=sc.nextInt();
          System.out.println("Enter the"+n+"elements of an Array:");
          ArrayList<Integer> values=new ArrayList<>();
          for (int i = 0; i < n; i++) {
            int num=sc.nextInt();
            values.add(num);
          }
          System.out.println("Index?:");
          int index=sc.nextInt();
           System.out.println("value?:");
          int value=sc.nextInt();
          values.set(index,value);
          System.out.println(values);
         sc.close();

    }
}
//  if (index >= 0 && index <= numbers.size()) {
//             numbers.add(index, value);
//             System.out.println("Updated ArrayList: " + numbers);
//         } else {
//             System.out.println("Invalid index! Must be between 0 and " + numbers.size());
//         }
