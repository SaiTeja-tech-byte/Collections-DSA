package intermediateProblem;
import java.util.*;
public class rePlaceChar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    String name=sc.nextLine();
    String result=replace(name);
    System.out.println(result);
    sc.close();

    }
    public static String replace(String name){
          StringBuilder sb=new StringBuilder();
         for (int i = 0; i < name.length(); i++) {
            char c=name.charAt(i);
            if(c=='A'){
             sb.append('B');
            }else if(c=='a'){
        sb.append('@');
            }else if(c=='1'){
           sb.append('2');
            }
            else{
              sb.append(c);
            }
         }
        return sb.toString();
    }

}
