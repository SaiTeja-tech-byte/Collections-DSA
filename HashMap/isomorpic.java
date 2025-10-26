package HashMap;
import java.util.*;
public class isomorpic {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     String tx1=sc.nextLine();
     String txt2=sc.nextLine();
     boolean   result=isIsomorpic(tx1,txt2);
     if(result){
     System.out.println("Isomorphic");
     }else{
      System.out.println("Not Isomorpic");
     }
     sc.close();;
        }
        public static boolean isIsomorpic(String txt1,String txt2){
          if(txt1.length()!=txt2.length()) return false;
          HashMap<Character,Character> map=new HashMap<>();
         HashMap<Character,Character> revMap=new HashMap<>();
           for(int i=0;i<txt1.length();i++){
            char ch1=txt1.charAt(i);
            char ch2=txt2.charAt(i);

            if(map.containsKey(ch1)){
                if(map.get(ch1)!=ch2){
                  return false;
                }
            }else{
              map.put(ch1,ch2);
            }

            if(revMap.containsKey(ch2)){
                if(revMap.get(ch2)!=ch1){
                  return false;
                }
            }else{
              revMap.put(ch2,ch1);
            }
           }
         return true;
        }
}
