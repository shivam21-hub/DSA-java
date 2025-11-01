package STACKS;

import java.util.*;

public class CopyStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        int n = sc.nextInt();
        System.out.println("Enter the elements");
        for (int i = 1;i<=n;i++){
            int x = sc.nextInt();
            st.push(x);
        }
        System.out.println(st);
        // REVERSE ORDER st
        Stack<Integer> rt = new Stack<>();
        while (st.size()>0){
            // ONE METHOD
//            int y = st.peek();
//            rt.push(y);
//            st.pop();

            // ANOTHER METHOD
            rt.push(st.pop());
        }
        System.out.println(rt);
        // REVERSE rt
        Stack<Integer> pt = new Stack<>();
        while (rt.size()>0){
            pt.push(rt.pop());
        }
        System.out.println(pt);
    }
}
