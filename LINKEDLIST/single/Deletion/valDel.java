package LINKEDLIST.single.Deletion;

public class valDel {
    
static class Node{
       int data;
       Node next;
       Node(int data1){
        this.data=data1;
        this.next=null;
       }
       
    }//converting arr to LL
    static class Linkedlist{
       public static Node convertArr2LL(int [] arr){
        Node head=new Node(arr[0]);
        Node mover=head;
        for (int i = 1; i < arr.length; i++) {
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp; 
        }
        return head;
       }
    
    //print
    public static void print(Node head){
        while(head!=null){
         System.out.print(head.data+" ");
         head=head.next;
        }
        System.out.println();
    }
    //value elementDel
    public static Node kthDel(Node head,int val){
        if(head==null){
            return null;
        }
        
         if(head.data == val){ 
        return head.next;
    }
        Node temp=head;
        Node prev=null;
        while(temp!=null){
            
            if(temp.data==val){
                prev.next=prev.next.next;
                break;
            }
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
}

    // Main
    public static void main(String[] args) {
        int arr[]={1,21,31,40,48};
        int val=21;
        Node head=Linkedlist.convertArr2LL(arr);
        head=Linkedlist.kthDel(head,val);
        Linkedlist.print(head);

    }
}

