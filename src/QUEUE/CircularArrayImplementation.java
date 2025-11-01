package QUEUE;

public class CircularArrayImplementation {
    public static class Circular_queueArr{
        int[] arr = new int[5];
        int n = arr.length;
        int f = -1;
        int r = -1;
        int size = 0;
        void add(int x){
            if(size==0){
                f = r = 0;
                arr[0] = x;
            } else if (size==n) {
                System.out.println("Queue is full");
                return;
            } else if (r==n-1) {
                r = 0;
                arr[0] = x;
            } else if (r < n-1) {
                arr[++r] = x;
            }
            size++;
        }
        int remove(){
            if(size==0){
                System.out.println("Queue is empty");
                return -1;
            }
            else {
                int val = arr[f];
                if(f==n-1) f = 0;
                else f++;
                size--;
                return val;
            }
        }
        int peek(){
            if(size==0){
                System.out.println("Queue is empty");
                return -1;
            }
           else return arr[f];
        }
        void display(){
            if(size==0){
                System.out.println("Queue is empty");
                return;
            }
            else if(f<=r){
                for (int i = f ; i<=r;i++){
                    System.out.print(arr[i]+" ");
                }
            } else if (r<f) {
                for (int i = f;i<=n-1;i++){
                    System.out.print(arr[i]+" ");
                }
                for (int i =0;i<=r;i++){
                    System.out.print(arr[i]+" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Circular_queueArr q = new Circular_queueArr();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.display();
        q.remove();
        q.display();
        q.add(8);
        q.display();
        q.add(10);
        q.display();
        System.out.println(q.peek());
        System.out.println(q.size);
        for (int i =0;i<q.arr.length;i++){
            System.out.print(q.arr[i]+" ");
        }
    }
}
