package LINKEDLIST.single.Insertion;

public class insertTail {
    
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

    public static Node insertTail(Node head,int val){
        if(head==null){
            return head;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        Node newNode= new Node(val);
        temp.next=newNode;
        return head;
    }
}

    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
       int  val=10;
        Node head=Linkedlist.convertArr2LL(arr);
         head=Linkedlist.insertTail(head,val);
        Linkedlist.print(head);
    }
}

