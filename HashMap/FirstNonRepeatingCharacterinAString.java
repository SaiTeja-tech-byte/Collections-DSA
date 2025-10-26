package HashMap;

import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatingCharacterinAString {
    public static void main(String[] args) {
        
    Scanner sc=new Scanner(System.in);
    String name=sc.nextLine();
     Map<Character,Integer> value=new HashMap<>();
    for(char ch:name.toCharArray()){
        value.put(ch,value.getOrDefault(ch,0)+1);
    }
   
    for (char ch1 : name.toCharArray()) {
            if (value.get(ch1) == 1) {
                System.out.println("First non-repeating character: " + ch1);
                break;
            }
        }

       sc.close();
   
    }
}

