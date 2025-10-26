package LINKEDLIST.single.Insertion;

public class insertBeforeValue {
    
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

    public static Node insertBeforValue(Node head,int element,int k){
        if(head==null){
            return head;
        }
       if(head.data==k){
        return new Node(element,head);
       }
       
        Node temp=head;
   
        while(temp!=null){
            
            if(temp.next.data==k){
                Node x=new Node(element,temp.next);
                temp.next=x;
          
                break;
            }
          
            temp=temp.next;
        }
        return head;
    }
}

    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
       int  element=10;
       int k=5;
        Node head=Linkedlist.convertArr2LL(arr);
         head=Linkedlist.insertBeforValue(head,element,k);
        Linkedlist.print(head);
    }
}




