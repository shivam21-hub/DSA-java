package DOUBLYLINKEDLIST;

public class BasicDLL {
    public static class Node{
        int val;
        Node next; // null
        Node prev; // null
        Node(int val){
            this.val = val;
        }
    }
    public static void diplay(Node head){
        Node temp = head;
        while(temp!= null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void diplay2(Node tail){
        Node temp = tail;
        while(temp!= null){
            System.out.print(temp.val+" ");
            temp = temp.prev;
        }
        System.out.println();
    }
    public static void diplayRandomNode(Node random){
        Node temp = random;
        // moves this temp backward to the head
        while(temp.prev!= null){
            temp = temp.prev;
        }
        while (temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static Node insertAtHead(Node head, int x){
        Node t = new Node(x);
        t.next = head;
        head.prev = t;
        head = t;
        return head;
    }
    public static void insertAtTail(Node head,int x){
        Node temp = head;
        while(temp.next!=null){
             temp = temp.next;
        }
        Node t = new Node(x);
        temp.next = t;
        t.prev = temp;

    }
    public static void insertAtIdx(Node head,int idx,int x){
        Node temp = head;
        for(int i = 1;i<idx;i++){
            temp = temp.next;
        }
        Node t = new Node(x);
        Node r = temp.next;
        r.prev = t;
        t.prev = temp;
        t.next = r;
        temp.next = t;
    }
    public static void main(String[] args) {
        // 4 10 2 99 13
        Node a = new Node(4);
        Node b = new Node(10);
        Node c = new Node(2);
        Node d = new Node(99);
        Node e = new Node(13);
        a.prev = null;
        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;
        e.next = null;
        diplay(a);
//        diplay2(e); // REVERSE THE LIST
//        diplayRandomNode(c);
//        Node newheaad = insertAtHead(a,30);
//        diplay(newheaad);
//        insertAtTail(a,45);
//        diplay(a);
        insertAtIdx(a,3,50);
        diplay(a);
    }
}
