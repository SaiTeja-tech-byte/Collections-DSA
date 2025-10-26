package ARRAYS;

public class palindrome {
    public static void main(String[] args) {
    String txt="Mada M";
   String lower= txt.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
   StringBuilder sb=new StringBuilder(lower);
   String reverse=sb.reverse().toString();
   if(lower.equals(reverse)){
    System.out.println("palindrome");
   }else{
    System.out.println("Not palindrome");
   }
}
}
