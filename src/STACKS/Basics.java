package STACKS;
import java.util.Stack;
public class Basics {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        System.out.println(st);
        System.out.println("Size is "+st.size());
        st.push(5);
        st.push(23);
        st.push(12);
        st.push(25);
        // PEEK -> last element
        System.out.println(st.peek());
        System.out.println(st);
        // POP -> delete last element
        st.pop();
        System.out.println(st);
        System.out.println("Size is "+st.size());
        while (st.size()>1){
            st.pop();
        }
        System.out.println(st.peek());
        System.out.println(st);
    }
}
