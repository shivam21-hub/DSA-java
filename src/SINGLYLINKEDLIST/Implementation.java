package SINGLYLINKEDLIST;

public class Implementation {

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
        void insertAtEnd(int val){
            Node temp = new Node(val);
            if(head == null){
                head = temp;
                tail = temp;
            }
            else {
                tail.next = temp;
            }
            tail = temp;
            size++;
        }
        void display(){
            Node temp = head;
            while (temp != null){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
            System.out.println();
        }
//        int size(){
//            int count = 0;
//            while (head != null){
//                count++;
//                head = head.next;
//            }
//            return count;
//        }

        void insertAtStart(int val){
            Node temp = new Node(val);
            if(head == null){ // empty list
                insertAtEnd(val);
            }
            else { // non empty list
                temp.next = head;
                head = temp;
            }
            size++;
        }

        void insertAtIndex(int idx, int val){
            Node t = new Node(val);
            Node temp = head;
            if(idx == size){
                insertAtEnd(val);
                return;
            }
            else if (idx == 0){
                insertAtStart(val);
                return;
            }
            else if(idx < 0 || idx > size){
                System.out.println("Wrong Index");
                return;
            }
            for (int i = 1;i<=idx-1 ;i++){
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
            size++;
        }

        void deleteAt(int idx){
            if (idx == 0){
                head = head.next;
                size--;
                return;
            }
           Node temp = head;
            for (int i =1;i<=idx-1;i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
            if(idx == size-1){
                tail = temp;
            }
            size--;
        }

        int getAt(int idx){
             if(idx < 0 || idx > size){
                System.out.println("Wrong Index");
                return -1;
            }
            Node temp = head;
            for (int i=1;i<=idx;i++){
                temp = temp.next;
            }
            return temp.data;
        }
    }

    public static void main(String[] args) {
        linkedlist ll = new linkedlist();
        ll.insertAtEnd(4); // 4
        ll.display();
        ll.insertAtEnd(5); // 4 -> 5
        ll.display();
        ll.insertAtEnd(12); // 4 -> 5 -> 12
        ll.display();
        ll.insertAtStart(13); // 13 -> 4-> 5 -> 12
        ll.display();
        ll.insertAtIndex(1,20); // 13->20->4->5->12
        ll.display();
        ll.deleteAt(4);
        ll.display();
        System.out.println(ll.getAt(3));
        System.out.println(ll.size);
    }
}
