package LINKEDLIST.single.Deletion;

public class tailDel {
    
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
//print
      public static void print(Node head){
        while(head!=null){
            System.out.println(head.data+" ");
            head=head.next;
        }
        System.out.println();

      }
      //tail del
     public static Node tailDelete(Node head){
        if(head==null ||head.next==null){
            return head;
        }
        Node temp=head;
        while(temp.next.next!=null){
             temp=temp.next;
        }
        temp.next=null;
        return head;
     }
      

}
public static void main(String[] args) {
    int[] arr={1,2,3,4,5};
    Node head=Linkedlist.convertArr2LL(arr);
    head=Linkedlist.tailDelete(head);
    //System.out.println(head);    #it prints atcual memory address so 
     Linkedlist.print(head);   
}
}

