package problemsOnSLL;

public class addingTwoLL {
    
static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class LinkedList {
        public static Node convertToSLL(int[] arr) {
            if (arr.length == 0) return null;

            Node head = new Node(arr[0]);
            Node current = head;

            for (int i = 1; i < arr.length; i++) {
                current.next = new Node(arr[i]);
                current = current.next;
            }

            return head;
        }

        public static void print(Node head) {
            while (head != null) {
                System.out.print(head.data + " ");
                head = head.next;
            }
            System.out.println("null");
        }

       // addingTwoLL
       public static Node adding2LL(Node head1,Node head2){
        Node t1=head1;
        Node t2=head2;
        int carry=0;
        Node dummy=new Node(0);
        Node curr=dummy;
        while(t1!=null||t2!=null||carry!=0){
            int sum=carry;
            if(t1!=null){
             sum+=t1.data;
             t1=t1.next;
            }
             if(t2!=null){
             sum+=t2.data;
             t2=t2.next;
            }
            carry=sum/10;
            curr.next=new Node(sum%10);
            curr=curr.next;
        

        }
        return dummy.next;
       }
    }

    public static void main(String[] args) {
        int[] arr1 = {2,3,4};
        int[] arr2 = {5,6,7,8};
        
        Node head1 = LinkedList.convertToSLL(arr1);
         Node head2 = LinkedList.convertToSLL(arr2);
        Node head = LinkedList.adding2LL(head1,head2);
        LinkedList.print(head);
    }
}


