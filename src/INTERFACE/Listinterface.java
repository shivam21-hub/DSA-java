package INTERFACE;

import java.util.*;

public class Listinterface {
    public static void ArraylistExamples(){
        ArrayList<Integer> l = new ArrayList<>();
        l.add(1);
        l.add(2);
        l.add(3);
        System.out.println(l);
        System.out.println(l.get(2));
        l.remove(2);
    }
    public static void LinkedListExamples() {
        LinkedList<Integer> ll = new LinkedList<>();
        ll.add(1);
        ll.add(2);
        ll.add(3);
        System.out.println(ll);
        System.out.println(ll.get(2));
    }
    public static void StackEXamples(){
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        System.out.println(st);
        st.pop();
        System.out.println(st);
        System.out.println(st.peek());
    }
    public static void main(String[] args) {
        //ArraylistExamples();
        //LinkedListExamples();
        StackEXamples();
    }
}
