package LIST;

import java.util.*;

public class list1 {
    public static void main(String[] args) {
        List<Integer>name=new ArrayList<>();
        name.add(99);
        name.add(29);
        name .add(49);
        name.set(0,39);    //this method will update or sets value by index
        name.add(1,1);    //this method will insert valueby index number
        name.remove(1);           // this method will remove element by index value
        Collections.sort(name);       //this method will sort list

         if(name.contains(39)){          //it checks element present in the list or not
            System.out.println("True");
         }
         
        for(int i:name){
            System.out.println(i);
        }

        int index=name.indexOf(29);      //this prints index value of an element
         System.out.println(index);

        if( !name.isEmpty()){                       // checks list is empty
            System.out.println("not empty");
        }

        int Size=name.size();                    // checks size of list
        System.out.println(Size);

        int arr[]=new int[name.size()];
        for(int A1:arr){
            System.out.print(A1);
        }

        name.forEach(System.out::println);  //another method to print values of a list
    }
}
