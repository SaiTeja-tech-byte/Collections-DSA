package STACK;

public class basic {

   
    static class StackArray {
        int[] stack;
        int top;
        int capacity;

        public StackArray(int size) {
            stack = new int[size];
            capacity = size;
            top = -1;
        }

       
        public void push(int x) {
            if (isFull()) {
                System.out.println("Stack Overflow");
            }
            stack[++top] = x;
        }

        public int pop() {
            if (isEmpty()) {
                System.out.println("Stack Underflow");
                return -1;
            }
            return stack[top--];
        }

       
        public int top() {
            if (isEmpty()) {
                System.out.println("No top element");
                return -1;
            }
            return stack[top];
        }

       
        public int size() {
            return top + 1;
        }

       
        public boolean isEmpty() {
            return top == -1;
        }

      
        public boolean isFull() {
            return top == capacity - 1;
        }
    }

   
    public static void main(String[] args) {
        StackArray myStack = new StackArray(10); 
        myStack.push(1);
        myStack.push(2);
        myStack.push(3);
        myStack.push(10);

        System.out.println("Top  : "+myStack.top());    
        System.out.println("Pop  : "+myStack.pop());         
        System.out.println("Size : "+myStack.size());   
        System.out.println("Top  : "+myStack.top());     
    }
}
