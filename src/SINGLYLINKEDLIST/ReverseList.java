package SINGLYLINKEDLIST;

public class ReverseList {
    public static void dispaly(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void Reverse(Node head){
        if (head.next == null) return;
        Reverse(head.next);
        System.out.print(head.val+" ");
    }
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static Node reverse(Node head){
        if(head.next == null) return head;
        Node newhead = reverse(head.next);
        head.next.next = head;
        head.next = null;
        return newhead;
    }

    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(5);
        Node c = new Node(1);
        Node d = new Node(2);
        Node e = new Node(4);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        dispaly(a);
//        Reverse(a);
        a = reverse(a);
        dispaly(a);
    }
}
