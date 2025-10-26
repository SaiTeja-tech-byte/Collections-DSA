import java.util.HashMap;

public class romanTointeger {
    class Solution {
    public int romanToInt(String s) {
        HashMap<String,Integer> myMap=new HashMap<>();
        myMap.put("I",1);
        myMap.put("V",5);
        myMap.put("X",10);
        myMap.put("L",50);
        myMap.put("C",100);
        myMap.put("D",500);
        myMap.put("M",1000);
         int result = 0;
        int prev = 0;
        for(char s1:s.toCharArray()){
            String strch=String.valueOf(s1);
            int cur=myMap.get(strch);
            result =result+cur;
            if(cur>prev){
               result-=2*prev;
            }
            prev=cur;
            
        }
        return result;
    }
}
}
