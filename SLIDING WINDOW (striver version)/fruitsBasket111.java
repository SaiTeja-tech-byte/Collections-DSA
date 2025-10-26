import java.util.*;
public class fruitsBasket111 {
    public static int market(int fruits[],int basket[]){
        Set<Integer> list=new HashSet<>();
      int unplaced=0;
        for (int i = 0; i <fruits.length; i++) {
             boolean placed = false;
            for (int j = 0; j < basket.length; j++) {
                if(basket[j]>=fruits[i] && !list.contains(j)) {
                    list.add(j);
                    placed=true;
                    break;
                }
                }
                if(!placed){
                unplaced++;
            }
        }
        return unplaced;
    }
    public static void main(String[] args) {
        int fruits[]={4,2,5};
        int basket[]={3,5,4};
        int result=market(fruits,basket);
        System.out.println(result);
        }
}
