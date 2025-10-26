package LINKEDLIST;

public class Arr2LL {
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
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        Node head=Linkedlist.convertArr2LL(arr);
        Node temp=head;
        while (temp!=null){
            System.out.println(temp.data+" ");
            temp=temp.next;
        }
    }
}
