package SINGLYLINKEDLIST;

public class Basics {
    public static void insertAtEnd(Node head, int val){
        Node temp = new Node(val);
        Node t = head;
        while (t.next!=null){
            t = t.next;
        }
        t.next = temp;
    }

    // TO FIND THE LENGTH OF LINKED LIST
    public static int length(Node head){
        int count = 0;
        while (head != null){
            count++;
            head = head.next;
        }
        return count;
    }

    //  PRINT USING RECURSION
    public static void recPrint(Node head){
        if(head == null) return;
        System.out.print(head.data+" ");
        recPrint(head.next);
    }

    // TO PRINT LINKED LIST INN REVERSE ORDER
    public static void RevPrint(Node head){
        if(head == null) return;
        RevPrint(head.next);
        System.out.print(head.data+" ");
    }

    // PRINT USING LOOP
    public static void print(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }

    }
    public static class Node{
        int data; // value
        Node next; // address of next node
        Node(int data){
            this.data = data;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(3);
        Node c = new Node(8);
        Node d = new Node(9);
        Node e = new Node(16);
        // 5-> 3-> 8->9->16
        a.next = b; // 5 ->3 8 9 19
        b.next = c; // 5-> 3-> 8 9 16
        c.next = d; // 5->3->8->9 16
        d.next = e; // 5->3->8->9->16
        print(a);
        System.out.println();
        recPrint(a);
        System.out.println();
        RevPrint(a);
        System.out.println();
        int len = length(a);
        System.out.println(len);
        insertAtEnd(a,87);
        print(a);

//        Node temp = a;
//        while (temp != null){ // PRINTING LINKED LIST
//            System.out.print(temp.data+" ");
//            temp = temp.next;
//        }
//        System.out.println(a.data);
//        System.out.println(a.next.data);
//        System.out.println(a.next.next.data);
//        System.out.println(a.next.next.next.data);
//        System.out.println(a.next.next.next.next.data);
    }
}
