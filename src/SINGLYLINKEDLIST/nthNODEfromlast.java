package SINGLYLINKEDLIST;

public class nthNODEfromlast {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static Node RemoventhNode(Node head, int n){
        Node slow = head;
        Node fast = head;
        for (int i =1;i<=n;i++){
            fast = fast.next;
        }
        if (fast == null){
            head = head.next;
            return head;
        }
        while (fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return head;
    }
    public static Node nthNodefromEnd(Node head,int n){
        Node slow = head;
        Node fast = head;
        for(int i =1;i<=n;i++){
            fast = fast.next;
        }
        while (fast != null){
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }
    public static Node nthNode(Node head, int n){
        int size = 0;
        Node temp = head;
        while (temp != null){
            size++;
            temp = temp.next;
        }
        int m = size - n + 1;
        temp = head;
        for (int i =1;i<=m-1;i++){
            temp = temp.next;
        }
        return temp;
    }
    public static void display(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static Node Middle(Node head){
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public static Node deletemiddle(Node head){
        Node slow = head;
        Node fast = head;
        if(head.next == null) return null;
        while (fast.next.next!=null && fast.next.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;
        return head;
    }
    public static void main(String[] args) {
        Node a = new Node(100);
        Node b = new Node(13);
        Node c = new Node(4);
        Node d = new Node(5);
        Node e = new Node(12);
        Node f = new Node(10);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        // 100 13 4 5 12 10
//        Node q = nthNode(a,2);
//        System.out.println(q.data);
//        Node p = nthNodefromEnd(a,3);
//        System.out.println(p.data);
//        display(a);
//        a = RemoventhNode(a,2);
//        display(a);
        Node m = Middle(a);
        System.out.println(m.data);
        Node r = deletemiddle(a);
        display(r);
    }
}
