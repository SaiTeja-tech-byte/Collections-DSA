package ARRAYS;
import java.util.*;
public class reverseEachWord {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
    String txt=sc.nextLine();
    StringBuilder result=new StringBuilder();
    String[] ch=txt.split(" ");
    for(String run:ch){
        StringBuilder sb=new StringBuilder(run);
        result.append(sb.reverse().toString()).append(" ");
    }
    System.out.println(result);
    sc.close();
    }
     
}

// Q2️⃣ Reverse Each Word in a Sentence
// 👉 Input: "I love Java"
// 👉 Output: "I evol avaJ"