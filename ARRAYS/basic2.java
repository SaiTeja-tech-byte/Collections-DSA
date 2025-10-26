package ARRAYS;

import java.util.Scanner;

public class basic2 {
    public static String reverse(String txt){
      StringBuilder sb=new StringBuilder(txt);
      String reversed=sb.reverse().toString();
      return reversed;
       
    }
 public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String txt=sc.nextLine();
    String result=reverse(txt);
    System.out.println(result);
    sc.close();
 }   
}

// 2️⃣ Reverse a String 

// 👉 Input: "Java"
// 👉 Output: "avaJ"