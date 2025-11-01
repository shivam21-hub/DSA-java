package STACKS;

public class LinkedListImplementation {
   public static class Node{ // user defined data type
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static class LLStack{ // user defined data structure
      private Node head = null;
      private int size = 0;
       void push(int x){
           Node temp = new Node(x);
           temp.next = head;
           head = temp;
           size++;
       }
       void displayrec(Node h){
           if(h==null) return;
           displayrec(h.next);
           System.out.print(h.val+" ");
       }
       void display(){
           displayrec(head);
           System.out.println();
       }
       void displayreverse(){
           Node temp = head;
           while(temp!=null){
               System.out.print(temp.val+" ");
               temp = temp.next;
           }
           System.out.println();
       }
       int size(){
           return size;
       }

       int peek(){
           if(head==null){
               System.out.println("Stack is empty");
               return -1;
           }
           return head.val;
       }

       int pop(){
           if(head==null){
               System.out.println("Stack is empty");
               return -1;
           }
           int x = head.val;
           head = head.next;
           return x;
       }
    }

    public static void main(String[] args) {
        LLStack st = new LLStack();
        st.push(4);
        st.display(); // 4
        st.push(5);
        st.display(); // 4 5
        st.push(6);
        st.display(); // 4 5 6
        st.push(10);
        st.display(); // 4 5 6 10
        st.push(15);
        st.display(); // 4 5 6 10 15
        st.pop();
        st.display(); // 4 5 6 10
        st.push(9);
        st.display(); // 4 5 6 10 9
        System.out.println(st.size());
    }
}

