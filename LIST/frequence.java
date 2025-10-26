package LIST;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class frequence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> values=new ArrayList<>(Arrays.asList(1,2,3,4,3,5,12));
        System.out.println("Enter element to check frequence:");
        int freq=sc.nextInt();
        int count=0;
        for (int i = 0; i <values.size(); i++) {
            if(freq==values.get(i)){
             count++;
            }
        }
        System.out.println("frequence:"+count);
        sc.close();
    }
}