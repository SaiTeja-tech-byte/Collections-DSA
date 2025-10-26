public class mergeSortedLL {
    
    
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

    public static Node mergeSort(Node head1,Node head2){
        Node t1=head1;
        Node t2=head2;
        Node dummy=new Node(-1);
     Node temp=dummy;
        while(t1!=null&&t2!=null){
            if(t1.data<t2.data){
              temp.next=t1;
              temp=t1;
              t1=t1.next;
            }else{
                temp.next=t2;
              temp=t2;
              t2=t2.next;
            }
        }if(t1!=null){
            temp.next=t1;
        }
        if(t2!=null){
            temp.next=t2;
        }
        return dummy.next;
       
    }
}

    public static void main(String[] args) {
        int t1[]={1,2,3,4,5};
        int t2[]={2,3,4,5,};


        Node head1=Linkedlist.convertArr2LL(t1);
        
        Node head2=Linkedlist.convertArr2LL(t2);
        Node listF=Linkedlist.mergeSort(head1,head2);
        Linkedlist.print(listF);
    }
}


