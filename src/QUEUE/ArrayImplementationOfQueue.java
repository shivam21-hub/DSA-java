package QUEUE;

import java.util.*;

public class ArrayImplementationOfQueue {
    public static class queue{
        int[] arr = new int[10];
        int front = -1;
        int rear = -1;
        int size = 0;
        void add(int x){
            if (rear== arr.length-1){
                System.out.println("Queue is full");
                return;
            }
            if(front==-1) {
                front = rear = 0;
                arr[0] = x;
            }
            else {
                arr[++rear] = x;
            }
            size++;
        }

        int remove(){
            if(size==0){
                System.out.println("Queue is empty");
                return -1;
            }
            int x = arr[front];
            front++;
            size--;
            return x;
        }

        int peek(){
            if(size==0){
                System.out.println("Queue is empty");
                return -1;
            }
            return arr[front];
        }

        void display(){
            for (int i =front;i<=rear;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        queue q = new queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.display();
        q.remove();
        q.display();
        q.remove();
        q.display();
        System.out.println(q.peek());
        System.out.println(q.size);
    }
}
