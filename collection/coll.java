package collection;
import java.util.*;

public class coll{
    public static void main(String[] args){
        Collection<Object> values=new ArrayList<>();
        values.add(1);
        values.add(2);
        values.add("sai");
        for(Object i:values){
            System.out.println(i);
        }
    }
}