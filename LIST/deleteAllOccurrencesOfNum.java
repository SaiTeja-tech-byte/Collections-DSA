package LIST;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class deleteAllOccurrencesOfNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> values=new ArrayList<>(Arrays.asList(1,2,3,4,3,5,12));
        System.out.println("Delete:");
        int num=sc.nextInt();
        for (int i = 0; i < values.size(); i++) {
            if(values.get(i)==num){
                values.remove(i);
            }
        }System.out.println(values);
    sc.close();
    }
}
