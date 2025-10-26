package HashMap;
import java.util.*;
public class Anagram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String text=sc.nextLine();
        String text2=sc.nextLine();

    text = text.replaceAll("\\s+", "").toLowerCase();
text2 = text2.replaceAll("\\s+", "").toLowerCase();

   

        Map<Character,Integer> value1=new HashMap<>();
        for (char ch1 : text.toCharArray()) {
            value1.put(ch1,value1.getOrDefault(ch1,0 )+1);
        }

        Map<Character,Integer> value2=new HashMap<>();
        for (char ch2 : text2.toCharArray()) {
            value2.put(ch2,value2.getOrDefault(ch2,0 )+1);
        }
           if(value1.equals(value2)){
            System.out.println("Anagram");
           }
           else{
            System.out.println("Not anagram");
           }
sc.close();
    }
}
