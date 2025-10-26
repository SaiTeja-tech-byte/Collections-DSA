package ARRAYS;
import java.util.*;
public class anagaram {
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String txt1=sc.nextLine();
     String txt2=sc.nextLine();
   String lower1= txt1.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
   String lower2= txt2.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
    char[] ch1=lower1.toCharArray();
    char[] ch2=lower2.toCharArray();
Arrays.sort(ch1);
Arrays.sort(ch2);
if(Arrays.equals(ch1,ch2)){
    System.out.println("Anagram");
}else{
    System.out.println("Not Anagram");
}
sc.close();
   } 
}

//earth
//heart