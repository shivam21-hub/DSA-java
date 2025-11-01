package STACKS;

import java.util.Stack;

public class NextGreaterElement {
    public static int[] NextGreater(int[] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] res = new int[n];
        res[n-1] = -1;
        st.push(arr[n-1]);
        for (int i = n-2;i>=0;i--){
            while (st.peek()<arr[i] && !st.isEmpty()){
                st.pop();
            }
            if(st.isEmpty()) res[i] = -1;
            else res[i] = st.peek();
            st.push(arr[i]);
        }

        return res;
    }
    public static void main(String[] args) {
        int[] arr = {1,3,2,1,8,6,3,4};
 //      int[] res = new int[arr.length];
//        for (int i =0;i< arr.length;i++){
//            res[i] = -1;
//            for (int j= i+1;j< arr.length;j++){
//                if(arr[j] > arr[i]){
//                    res[i]= arr[j];
//                    break;
//                }
//            }
//        }
//        for (int i:arr){
//            System.out.print(i+" ");
//        }
//        System.out.println();
//        for (int i : res){
//            System.out.print(i+" ");
//        }
        int[] res = NextGreater(arr);
        for(int i:res){
            System.out.print(i+" ");
        }
    }
}
