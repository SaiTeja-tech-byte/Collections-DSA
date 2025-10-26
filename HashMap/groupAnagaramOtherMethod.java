package HashMap;
//import java.util.Set;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
//import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Arrays;

public class groupAnagaramOtherMethod {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        sc.nextLine();
        List<String> value=new ArrayList<>();
        for (int i = 0; i < size; i++) {
            value.add(sc.nextLine());
        }
    
 Map<String,List<String>> Map1=new HashMap<>();
   
    for (String str : value) {
        char[] ch=str.toCharArray();
        Arrays.sort(ch);
        String key=new String(ch);

 if(!Map1.containsKey(key)){
       Map1.put(key,new ArrayList<>());
    }
    Map1.get(key).add(str);
    
    }
    
   
        
     for (Map.Entry<String, List<String>> entry : Map1.entrySet()) {
            System.out.println(entry.getValue());
        }

      
        sc.close();
    }
}
