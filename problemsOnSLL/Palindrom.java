package problemsOnSLL;

import java.util.ArrayList;
import java.util.List;

public class Palindrom {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }

        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    static class LinkedList {
        public static Node convertArr2LL(int[] arr) {
            if (arr.length == 0) return null;

            Node head = new Node(arr[0]);
            Node mover = head;
            for (int i = 1; i < arr.length; i++) {
                Node temp = new Node(arr[i]);
                mover.next = temp;
                mover = temp;
            }
            return head;
        }

        public static void print(Node head) {
            while (head != null) {
                System.out.print(head.data + " ");
                head = head.next;
            }
            System.out.println();
        }

        public static boolean isPalindrome(Node head) {
            List<Integer> list = new ArrayList<>();
            Node temp = head;

            while (temp != null) {
                list.add(temp.data);
                temp = temp.next;
            }

            int i = 0;
            int j = list.size() - 1;

            while (i < j) {
                if (!list.get(i).equals(list.get(j))) return false;
                i++;
                j--;
            }

            return true;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 1};

        Node head = LinkedList.convertArr2LL(arr);
        boolean isPalindrome = LinkedList.isPalindrome(head);
        LinkedList.print(head);
        System.out.println("Is Palindrome: " + isPalindrome);
    }
}
