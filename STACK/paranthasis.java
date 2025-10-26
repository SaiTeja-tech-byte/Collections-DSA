package STACK;

public class paranthasis {

   
    static class StackArray {
        String [] stack;
        int top;
        int capacity;

        public StackArray(int size) {
            stack = new String[size];
            capacity = size;
            top = -1;
        }

       
        public void push(String x) {
            if (isFull()) {
                System.out.println("Stack Overflow");
            }
            stack[++top] = x;
        }

        public String pop() {
            if (isEmpty()) {
                System.out.println("Stack Underflow");
            
            }
            return stack[top--];
        }

       
        public String top() {
            if (isEmpty()) {
                System.out.println("No top element");
    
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
    public static boolean ismatching(char open,char t){
        return (open=='{' && t=='}') ||(open=='[' && t==']')|| (open=='(' && t==')');
    }
     public static boolean areBalanced(String expr) {
        String txt="{()}";
         StackArray myStack = new StackArray(txt.length()); 
        for (int i = 0; i <txt.length(); i++) {
            char t=txt.charAt(i);
        if(t=='(' ||t=='{'||t=='['){
            myStack.push(String.valueOf(t));
        }
        else{
            if(t==')' ||t=='}'||t==']'){
                if(myStack.isEmpty()) return false;
                char open=myStack.pop().charAt(i);
                if(!ismatching(open,t)) return false;
            }
        }
      
        }
        return myStack.isEmpty();

    }

public static void main(String[] args) {
        String txt = "{()}";

        if (areBalanced(txt)) {
            System.out.println("Parentheses are balanced.");
        } else {
            System.out.println("Parentheses are NOT balanced.");
        }
    }
   
    
}
