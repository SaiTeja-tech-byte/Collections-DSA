package LIST;


import java.util.ArrayList;
import java.util.Scanner;

public class iInsertAndDisplay {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of an Array:");
        int n=sc.nextInt();
        System.out.println("Enter the "+" "+n+" "+"elements:");
        ArrayList<Integer> values=new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int num=sc.nextInt();
            values.add(num);
           // Collections.sort(values);       // if sort needed
        }
        System.out.println(values);
         sc.close();
    }
}
