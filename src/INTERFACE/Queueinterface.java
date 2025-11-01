package INTERFACE;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class Queueinterface {
    public static void PriorityQueueExamples(){
       // PriorityQueue<Integer> pq = new PriorityQueue<>(); // min PQ
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder()); // max PQ
        pq.add(11);
        pq.add(5);
        pq.add(15);
        pq.add(3);
        System.out.println(pq);
        System.out.println(pq.peek());
        pq.remove();
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq);
    }

    public static void QueueExamples(){
        LinkedList<Integer> lq = new LinkedList<>();
        lq.offer(1);
        lq.offer(2);
        lq.offer(3);
        lq.add(4);
        System.out.println(lq);
        System.out.println(lq.element());
        lq.pop();
        System.out.println(lq);
    }
    public static void main(String[] args) {
       // QueueExamples();
        PriorityQueueExamples();
    }
}
