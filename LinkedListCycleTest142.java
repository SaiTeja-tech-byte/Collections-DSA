class ListNode {
    int val;
    ListNode next;
    ListNode(int x) {
        val = x;
        next = null;
    }
}

public class LinkedListCycleTest142 {

    // Step 1: Create a linked list with a cycle at position `pos`
    public static ListNode createListWithCycle(int[] arr, int pos) {
        if (arr.length == 0) return null;

        ListNode head = new ListNode(arr[0]);
       ListNode Mover= head;
        ListNode cycleEntry = null;

        for (int i = 1; i < arr.length; i++) {
           ListNode temp = new ListNode(arr[i]);
            Mover.next = temp;
            Mover=temp;
            if (i == pos) {
                cycleEntry = temp;
            }
        }

        // Handle case where pos = 0 (cycle at head)
        if (pos == 0) cycleEntry = head;

        if (pos != -1) {
            Mover.next = cycleEntry;
        }

        return head;
    }

    // Detect cycle using Floyd’s Algorithm
    public static ListNode hasCycle(ListNode head) {
        if (head == null || head.next == null) return null;

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast){
                ListNode entry=head;
                while(entry!=slow){
                    entry=entry.next;
                    slow=slow.next;
                }
                return entry;

            }
            
        }

        return null;
    }

    // Step 3: Main to test
    public static void main(String[] args) {
        int[] arr = {-1,-7,7,-4,19,6,-9,-5,-2,-5};
        int pos = 6; // Tail will connect to index 1 (value 2)

        ListNode head = createListWithCycle(arr, pos);
       ListNode cycleStart=hasCycle(head);
       if(cycleStart!=null){
        System.out.println(cycleStart.val);
       }else{
        System.out.println("No cycle");
       }
        

    }
}
