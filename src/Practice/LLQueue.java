package Practice;
import java.util.*;
public class LLQueue {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static class LlQueue{
        Node head = null;
        Node tail = null;
        int size = 0;
        void add(int x){
            Node temp = new Node(x);
            if(size==0){
                head=tail=temp;
            }
            else {
                tail.next = temp;
                tail = temp;
            }
            size++;
        }
        int remove(){
            if(size==0){
                System.out.println("Queue is empty");
                return -1;
            }
            int  x = head.val;
            head = head.next;
            size--;
            return x;
        }
        int peek(){
            if(size==0){
                System.out.println("Queue is empty");
                return -1;
            }
            return head.val;
        }
        void display(){
            Node temp = head;
            while (temp!=null){
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        LlQueue q = new LlQueue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.display();
        q.remove();
        q.display();
        System.out.println(q.peek());
        System.out.println(q.size);
    }
}
