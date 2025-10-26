package rough;

public class creation1 {
    
 static class Node{
        int data;
        Node next;
        Node(int data1 ){
            this.data=data1;
            this.next=null;
        }
    }
    static class linkedList{
    public static Node convertArr2LL(int arr[]){
        Node  head=new Node(arr[0]);
         Node mover=head;
         for (int i = 1; i < arr.length; i++) {
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
         }
         return head;
    }
    public static void print(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
        System.out.println("null");
    }
}
    public static void main(String[] args) {
       int arr[]={1,2,3,4,5};
       Node head=linkedList.convertArr2LL(arr);
       
        linkedList.print(head);
    }
}

