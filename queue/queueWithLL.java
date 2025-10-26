package queue;

public class queueWithLL {//LL

    static class QueueLinkedList {

        // Node class for linked list
        class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        private Node front; // front of queue
        private Node rear;  // rear of queue
        private int capacity; // max size (optional for LL)
        private int size;  // current size

        public QueueLinkedList(int size) {
            this.capacity = size;
            this.size = 0;
            this.front = null;
            this.rear = null;
        }

        public void enqueue(int x) {
            if (isFull()) {
                System.out.println("Queue Overflow");
                return;
            }
            Node newNode = new Node(x);
            if (rear == null) { // first element
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
            size++;
        }

        public int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue Underflow");
                return -1;
            }
            int value = front.data;
            front = front.next;
            if (front == null) { // queue became empty
                rear = null;
            }
            size--;
            return value;
        }

        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }
            return front.data;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public boolean isFull() {
            return size == capacity;
        }

        public int size() {
            return size;
        }
    }

    public static void main(String[] args) {
        QueueLinkedList q = new QueueLinkedList(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("Front element: " + q.peek());   // 10
        System.out.println("Removed: " + q.dequeue());      // 10
        System.out.println("Queue size: " + q.size());      // 2
    }
}
