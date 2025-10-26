package problemsOnSLL;

public class removeDuplicatesOfSorted {
    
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

        public static Node removeDuplicates(Node head) {
            if(head==null || head.next==null) return head;
              Node curr=head;
               while (curr != null && curr.next != null){
                if(curr.data==curr.next.data){
                    curr.next=curr.next.next;
                }else{
                    curr=curr.next;
                }
               }
               return head;

        }
    }

    public static void main(String[] args) {
        int[] arr = {1,1, 2, 3, 4, 5};
        Node head = LinkedList.convertToSLL(arr);
        head = LinkedList.removeDuplicates(head);
        LinkedList.print(head);
    }
}

