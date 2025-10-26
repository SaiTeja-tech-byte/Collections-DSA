package problemsOnSLL;

// import java.util.ArrayList;
// import java.util.List;

public class splitLL {
    
static class Node{
        int data;
        Node next;
        Node(int data1,Node next1){
            this.data=data1;
            this.next=next1;
        }
        Node(int data2){
            
            this.data=data2;
            this.next=null;
        }
        
    }
    static class Linkedlist{
      public static Node convertArr2LL(int arr[]){
            Node head=new Node(arr[0]);
            Node Mover=head;
            for (int i = 1; i < arr.length; i++) {
                Node temp=new Node(arr[i]);
                Mover.next=temp;
                Mover=temp;
            }
            return head;
      }
    

     public static void print(Node head){
        while(head!=null){
         System.out.print(head.data+" ");
         head=head.next;
        }
        System.out.println();
    }

    public static Node[] split(Node head,int k){
      Node[] result = new Node[k];  //List<Node> list=new ArrayList<>();
       if(head==null) return result;
       int length=0;
       Node temp=head;
       while(temp!=null){
        length++;
        temp=temp.next;
       }
      
       
       int size=length/k;
       int remain=length%k;
       Node current=head;
  
       for (int i = 0; i <k; i++) {
             Node partHead=current;
            Node prev=null;
            int currentSize=size+(remain>0?1:0);
            remain--;
            for (int j = 0; j <currentSize; j++) {
               prev=current;
               if(current!=null) {
                current=current.next;
               }
               
            }
            if(prev!=null){
                prev.next=null;
               }
              result[i] = partHead;// list.add(partHead);

       }return result;
    }

    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9,10};
       int  k=3;
        Node head=Linkedlist.convertArr2LL(arr);
    //      List<Node> parts = Linkedlist.split(head, k);
       
    //     for (int i = 0; i < parts.size(); i++) {
    //         System.out.print("Part " + (i + 1) + ": ");
    //         Linkedlist.print(parts.get(i));
    // }  



        Node[] parts = Linkedlist.split(head, k);

        for (int i = 0; i < parts.length; i++) {
            System.out.print("Part " + (i + 1) + ": ");
            Linkedlist.print(parts[i]);
        }
    }
}

