package doubleLinked;

public class deleteTail {
    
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
    //delete head
    public static Node deletionHead(Node head){
        while(head==null||head.next==null){
            return null;
        }
        Node prev=head;
        head=head.next;
        head.back=null;
        prev.next=null;
         return head;
    }
    //delete tail
    public static Node deletionTail(Node head){
        while (head==null){
            return head;  // or null
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;            
        }
        Node prev=temp.back;
        prev.next=null;
        temp.back=null;
        return head;
    }
   
 }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        Node head=linkedList.convert2DLL(arr);
        head=linkedList.deletionTail(head);
        linkedList.print(head);
        
    }
    
}


