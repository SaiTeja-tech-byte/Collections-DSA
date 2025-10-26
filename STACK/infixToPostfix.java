package STACK;
import java.util.*;

public class infixToPostfix {
    static String postfix(String s){
        Stack<Character> st = new Stack<>(); 
        String ans = "";
        char[] ch = s.toCharArray();

        for(int i = 0; i < ch.length; i++){  
            if((ch[i]>='a' && ch[i]<='z') || (ch[i]>='A' && ch[i]<='Z') || (ch[i]>='0' && ch[i]<='9')){
                ans += ch[i];
            }
            else if(ch[i]=='('){
                st.push(ch[i]);
            }
            else if (ch[i]==')') {
                while(!st.isEmpty() && st.peek()!='('){
                    ans += st.peek();
                    st.pop();
                }
                if(!st.isEmpty()) st.pop(); // pop '('
            } 
            else {
                while(!st.isEmpty() && prec(ch[i]) <= prec(st.peek())){
                    ans += st.peek();
                    st.pop();
                }
                st.push(ch[i]);
            }
        }

        while(!st.isEmpty()){ 
            ans += st.peek();
            st.pop();
        }

        return ans;
    }

    static int prec(char n){   // corrected function
        switch (n) {
            case '^': return 3;
            case '*':
            case '/': return 2;
            case '+':
            case '-': return 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        String exp = "a+b*(c^d-e)^(f+g*h)-i";
        System.out.println(postfix(exp));
    }
}
