package ArrayDEQUE;

import java.util.ArrayDeque;

public class arrayDeque1 {
    public static void main(String[] args) {
        int arr[]={1,2,3};
        ArrayDeque<Integer> deque=new ArrayDeque<>();

for (int i = 0; i < arr.length; i++) {
    deque.offerLast(i);
}
  System.out.println(deque.peekLast());

    //     deque.offerFirst(1);
    //     deque.offerLast(10);
       
    //    // deque.pollFirst();
    //    // deque.pollLast();
    //     System.out.println(deque.peekFirst());//  1
    //     System.out.println(deque);
    //    // System.out.println(deque.poll());
    //    System.out.println(deque.pollLast());
    //    System.out.println(deque);



    }
    
}
