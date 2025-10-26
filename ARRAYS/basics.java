package ARRAYS;

import java.util.Scanner;

public class basics {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String txt1=sc.nextLine();
        String txt=txt1.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");;
        int Vowles=0;
        int Consonants=0;
        for(int i=0;i<txt.length();i++){
         char ch=txt.charAt(i);
         if(ch=='a'||ch=='e'||ch=='i'|| ch=='o' ||ch=='u'){
           Vowles++;
         }
         else{
            Consonants++;
         }
        }
        System.out.println("Vowels :"+Vowles +","+ "Consonents:"+Consonants);
        sc.close();
    }
}



// 👉 Input: "Hello World"
// 👉 Output: Vowels = 3, Consonants = 7
// (Use .charAt() and .length())