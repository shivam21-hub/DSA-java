package Practice;

public class LL {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static class linkedlist{
        Node head = null;
        Node tail = null;
        int size = 0;

        void insertAtEnd(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;
                tail = temp;
            } else {
                tail.next = temp;
            }
            size++;
        }
        void insertAtStart(int val){
            Node temp = new Node(val);
            if(head==null){
                insertAtEnd(val);
            }
            else {
                temp.next = head;
                head = temp;
            }
            size++;
        }
        void insertAtIndex(int idx, int val){
            Node temp = head;
            if(idx==0){
                insertAtStart(val);
            } else if (idx==size) {
                insertAtEnd(val);
            } else if (idx<0 && idx>size) {
                System.out.println("Wrong Input");
            }
            Node t = new Node(val);
            for(int i=1;i<=idx-1;i++){
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
            size++;
        }

        void delete(int idx){
            if(idx==0){
                head = head.next;
                size--;
                return;
            }
           Node temp = head;
            for(int i=1;i<=idx-1;i++){
                temp =temp.next;
            }
            temp.next = temp.next.next;
            size--;
        }
        int get(int idx){
             if (idx<0 && idx>size) {
                System.out.println("Wrong Input");
                return -1;
            }
             Node temp = head;
             for (int i=1;i<=idx;i++){
                 temp = temp.next;
             }
             return temp.data;
        }

        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        linkedlist ll = new linkedlist();
        ll.insertAtEnd(2);
        ll.display();
        ll.insertAtEnd(3);
        ll.display();
        ll.insertAtStart(4);
        ll.display();
        ll.insertAtStart(5);
        ll.display();
        ll.insertAtIndex(2,6);
        ll.display();
        ll.insertAtIndex(3,7);
        ll.display();
        System.out.println(ll.size);
        ll.delete(2);
        ll.display();
        System.out.println(ll.size);
        ll.delete(0);
        ll.display();
        System.out.println(ll.get(2));
    }
}
