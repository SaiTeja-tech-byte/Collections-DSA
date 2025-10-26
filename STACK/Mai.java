package STACK;
import java.util.*;

class MinStack {
    // ✅ directly creating stack here
    Stack<Long> st;
    long min;
    public MinStack() {
        st=new Stack<>();
    }

    // Push element
    public void push(int x) {
         Long v=(long)x;
        if (st.isEmpty()) {
            st.push(v);
            min = v;
        } else if (x >= min) {
            st.push(v);
        } else {
            // encode value if new min
            st.push(2 * v - min);
            min = v;
        }
    }

    // Pop element
    public void pop() {
        if (st.isEmpty()) return;

        long top = st.pop();
        if (top < min) {
            // restore old min
            min = 2 * min - top;
        }
    }

    // Top element
    public int top() {
        long top = st.peek();
        if (top >= min) {
            return (int)top;
        } else {
            return (int)min; // encoded → real top is min
        }
    }

    // Get minimum in O(1)
    public int getMin() {
        return (int)min;
    }
}

public class Mai {
    public static void main(String[] args) {
        MinStack st = new MinStack();

        st.push(5);
        st.push(3);
        st.push(7);
        st.push(2);

        System.out.println("Min: " + st.getMin()); // 2
        st.pop();
        System.out.println("Min: " + st.getMin()); // 3
        System.out.println("Top: " + st.top());    // 7
    }
}
