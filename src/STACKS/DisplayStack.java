package STACKS;

import java.util.Stack;

public class DisplayStack {
    public static void displayRec(Stack<Integer> st){
        if(st.isEmpty()) return;
        int x = st.pop();
       // System.out.print(x+" "); // REVERSE STACK
        displayRec(st);
        System.out.print(x+" "); // PRINT STACK SAME ORDER
        st.push(x);
    }
    public static void pushAtBottom( Stack<Integer> st, int x){
        if(st.isEmpty()){
            st.push(x);
            return;
        }
        int top = st.pop();
        pushAtBottom(st,x);
        st.push(top);
    }

    public static void reverse(Stack<Integer> st){
        if(st.size()==1) return;
        int top = st.pop();
        reverse(st);
        pushAtBottom(st,top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);

        displayRec(st);
        System.out.println();
        reverse(st);
        System.out.print(st);

//        Stack<Integer> rt = new Stack<>();
//        while (st.size()>0){
//            int x = st.pop();
//            rt.push(x);
//        }
//        while (rt.size()>0){
//            int y = rt.pop();
//            System.out.print(y+" ");
//            st.push(y);
//        }

//        int n = st.size();
//        int[] arr = new int[n];
//        for(int i = n-1;i>=0;i--){
//            arr[i] = st.pop();
//        }
//        for(int i =0;i<n;i++){
//            System.out.print(arr[i]+" ");
//            st.push(arr[i]);
//        }
    }
}
