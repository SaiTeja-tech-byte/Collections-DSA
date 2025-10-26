package STACK;


    
// Node class for Linked List
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Stack implementation using Linked List
class StackLL {
    private Node top; // head of LL acts as stack top
    private int size;

    public StackLL() {
        top = null;
        size = 0;
    }

    // Push element onto stack
    public void push(int x) {
        Node newNode = new Node(x);
        newNode.next = top; // insert at head
        top = newNode;
        size++;
    }

    // Pop element from stack
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int popped = top.data;
        top = top.next; // move head
        size--;
        return popped;
    }

    // Peek top element
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return top.data;
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Return size
    public int getSize() {
        return size;
    }
}

public class Main {
    public static void main(String[] args) {
        StackLL st = new StackLL();

        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println("Top element: " + st.peek()); // 30
        System.out.println("Popped: " + st.pop());       // 30
        System.out.println("Top element: " + st.peek()); // 20
        System.out.println("Size: " + st.getSize());     // 2
    }
}

