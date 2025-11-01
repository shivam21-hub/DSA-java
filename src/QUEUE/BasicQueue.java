package QUEUE;

import java.util.*;

public class BasicQueue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        Queue<Integer> Q = new ArrayDeque<>();
        while (q.size()>0){
            System.out.print(q.peek()+" ");
           Q.add(q.remove());
        }
        while (Q.size()>0){
            q.add(Q.remove());
        }
//        System.out.println(q);
//        q.remove();
//        System.out.println(q);
//        q.poll();
//        System.out.println(q);
//        System.out.println(q.peek());
    }
}
