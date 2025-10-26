package HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;


public class hash1 {
    public static void main(String[] args) {
        Map<String,Integer> marks=new HashMap<>();
        marks.put("Sai",85);
        marks.put("Prudhvi",89);
         marks.put("Sai",90); //duplicates not allowed
        System.out.println(marks);
        Set<String>key=marks.keySet();
        for(String keys:key){
            System.out.println(keys+":"+marks.get(keys));
        }
        
}
}
