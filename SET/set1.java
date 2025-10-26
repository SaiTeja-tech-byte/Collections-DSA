package SET;

import java.util.HashSet;
import java.util.Set;


public class set1 {
    public static void main(String[] args) {
        Set<Integer> values=new HashSet<>();
        values.add(24);
        values.add(39);
        values.add(4);
        values.add(22);
      values.add(24);//duplicates not allowed
        System.out.println(values);
    }
}
//print in random order