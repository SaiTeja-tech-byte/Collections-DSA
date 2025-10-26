package collection;
import java.util.*;

public class collectionArray {
    public static void main(String[] args) {
        Collection<Integer> values=new ArrayList<>();
        values.add(1);
        values.add(2);
        values.remove(1);
        for(int i:values){
            System.out.println(i);
        }

    }
}
