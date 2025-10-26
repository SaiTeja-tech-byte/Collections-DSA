package doubleLinked;

public class insertionKth {
    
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
 
 //insertion At kth position
 public static Node insertionAtK(Node head,int val,int k){
    if(head==null) return head;
    if(k==1) return new Node(val,head,null);
    Node temp=head;
    Node newNode =new Node(val,null,null);
    int cnt=1;
     while (temp!= null) {
        if (cnt == k) {
            newNode.next = temp;
            Node prev = temp.back;
            if (prev != null) prev.next = newNode;
            temp.back = newNode;
            newNode.back = prev;
           
        }
        
        cnt++;
          if (temp.next == null && cnt == k) {
            // Insert at tail
            temp.next = newNode;
            newNode.back = temp;
            return head;
        }

        temp=temp.next;
    }
    return head;
 }
}
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        Node head=linkedList.convert2DLL(arr);
        int val=10;
        int k=6;
         head=linkedList.insertionAtK(head,val,k);
        linkedList.print(head);
        
    }
    
}

