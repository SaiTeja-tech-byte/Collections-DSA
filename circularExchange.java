public class circularExchange {
    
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
    

    //  public static void print(Node head){
    //     while(head!=null){
    //      System.out.print(head.data+" ");
    //      head=head.next;
    //     }
    //     System.out.println();
    // }


    public static void print(Node head){
    if (head == null) return;
    Node temp = head;
    do {
        System.out.print(temp.data + " ");
        temp = temp.next;
    } while (temp != head);
    System.out.println();
}


    public static Node circular(Node head){
    
        if(head==null) return null;
        Node temp=head;
        while(temp.next!=null ){
            temp=temp.next;
        } 
        
        temp.next=head;

        return head;
    }
      public static void swapHeadTailValues(Node head) {
            if (head == null || head.next == head) return;

            Node temp = head;
            while (temp.next != head) {
                temp = temp.next;
            }
            // temp is now the tail node
            int val = temp.data;
            temp.data = head.data;
            head.data = val;
        }
    
}

    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
       
        Node head=Linkedlist.convertArr2LL(arr);
         head=Linkedlist.circular(head);
          System.out.println("Before swap:");
        Linkedlist.print(head);
        System.out.println("After swap:");
        Linkedlist.swapHeadTailValues(head);
        Linkedlist.print(head);
    }
}



