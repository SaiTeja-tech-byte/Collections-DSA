package ARRAYS;
import java.util.*;
public class removeVOW {
    public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    String txt=sc.nextLine();
    String lower=txt.toLowerCase().replaceAll("[^a-zA-Z0-9]","");
    StringBuilder sb=new StringBuilder();
    for(int i=0;i<lower.length();i++){
        char ch=lower.charAt(i);
        if(ch!='a'&&ch!='e'&&ch!='i'&& ch!='o' &&ch!='u'){
            sb.append(ch);
        }
    }
    System.out.println(sb.toString());
      sc.close();
    
    }

}


// Q1️⃣ Remove Vowels
// 👉 Input: "leetcode"
// 👉 Output: "ltcd"