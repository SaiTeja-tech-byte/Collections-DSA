package queue;

public class Queue {
    
    static class QueueArray {
        int[] queue;
        int front, rear, capacity;

        
        public QueueArray(int size) {
            capacity = size;
            queue = new int[capacity];
            front = 0;
            rear = -1;
        }

       
        public void enqueue(int x) {
            if (isFull()) {
                System.out.println("Queue Overflow");
            }
            rear++;                                                //when we inserting a value then increase rare++ to next position and adding value in it
            queue[rear] = x;
        }

       
        public int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue Underflow");
            }
            int value = queue[front];
            front++;
            return value;
        }

        
        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }
            return queue[front];
        }

        
        public boolean isEmpty() {
            return front > rear;
        }

        
        public boolean isFull() {
            return rear == capacity - 1;
        }

        
        public int size() {
            return isEmpty() ? 0 : rear - front + 1;
        }
    }

   
    public static void main(String[] args) {
        QueueArray q = new QueueArray(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("Front element: " + q.peek());   // 10
        System.out.println("Removed: " + q.dequeue());      // 10
        System.out.println("Queue size: " + q.size());      // 2
    }
}
