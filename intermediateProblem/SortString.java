package intermediateProblem;
import java.util.*;
public class SortString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
      List<String> names = new ArrayList<>();
        for(int i=0;i<n;i++){
            String name=sc.nextLine();
            names.add(name);
        }
          Collections.sort(names);
          for(String ans:names){
            System.out.println(ans);
          }
        sc.close();
        
    }
}
