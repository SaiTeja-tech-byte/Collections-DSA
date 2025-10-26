package LINKEDLIST.single.Insertion;

public class headInsert {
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

    public static Node insertHead(Node head,int val){
        Node temp=new Node(val);
        temp.next=head;
        head=temp;
        return head;
    }
}

    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
       int  val=10;
        Node head=Linkedlist.convertArr2LL(arr);
         head=Linkedlist.insertHead(head,val);
        Linkedlist.print(head);
    }
}
