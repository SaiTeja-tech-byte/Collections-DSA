package problemsOnDLL;

public class reverse {
    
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

    public static Node reverseList(Node head){
        if(head==null||head.next==null) return head;
    Node prev=null;
    Node cur=head;
    while(cur!=null){
        prev=cur.back;
        cur.back=cur.next;
        cur.next=prev;
        cur=cur.back;
    }return  prev.back;
    }
 }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        Node head=linkedList.convert2DLL(arr);
        head=linkedList.reverseList(head);
        linkedList.print(head);
        
    }
    
}

