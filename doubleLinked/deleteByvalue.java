package doubleLinked;

public class deleteByvalue {
    static class Node{
        int data;
        Node next;
        Node back;
        Node(int data1,Node next1,Node back1 ){
        this.data=data1;
        this.next=next1;
        this.back=back1;
        }
        Node(int data2){
            this.data=data2;
            this.next=null;
            this.back=null;
        }
    }

    static class linkedList{
    public static Node convert2DLL(int arr[]){
        Node head=new Node(arr[0]);
        Node prev=head;
        for (int i = 1; i < arr.length; i++) {
            Node temp=new Node(arr[i],null,prev);
            prev.next=temp;
            prev=temp;
        }
        return head;
    }

    public static void print(Node head){
        while(head!=null){
            System.out.println(head.data+" ");
            head=head.next;
        }
        System.out.println("null");
    }
    public static Node deleteWithValue (Node head,int val){
      if(head==null) return null;
      if(head.data==val){
        Node newHead=head.next;
        if(newHead!=null){
        newHead.back=null;
        head.next=null;
        }return newHead;
      }
       boolean found = false;
      Node temp=head;
    while(temp!=null){
        if(temp.data==val){
            Node prev=temp.back;
            Node front=temp.next;
            if(prev!=null) prev.next=front;
            if(front!=null) front.back=prev;
            temp.next=null;
            temp.back=null;
            break;
        }
         

        temp=temp.next;
    } 
    if (!found) {
        System.out.println("Value " + val + " not found in the linked list.");
    }
     return head;

    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        Node head=linkedList.convert2DLL(arr);
        int val=8;
        head=linkedList.deleteWithValue(head,val);
        linkedList.print(head);
        
    }
    
}
}
