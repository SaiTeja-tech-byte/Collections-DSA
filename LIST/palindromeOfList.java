package LIST;
import java.util.*;
public class palindromeOfList {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.print("Enter number of elements: ");
        int size = sc.nextInt();
        System.out.println("enter elements:");
        ArrayList<Integer> values=new ArrayList<>();
        for (int i = 0; i < size; i++) {
            int num=sc.nextInt();
            values.add(num);
        }
        ArrayList<Integer> rev=new ArrayList<>(values);
        Collections.reverse(values);
        System.out.println(rev);
        if (values.equals(rev)) {
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not palindrome");
        }
      sc.close();
    }
}
