package TREES;

import java.util.LinkedList;
import java.util.Queue;

public class Pre_In_Post_Order {
    static class Node{
        int val;
        Node left;
        Node right;
        public Node(int val) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    public static void Inorder(Node root){
        if(root==null) return;
        Inorder(root.left);
        System.out.print(root.val+" ");
        Inorder(root.right);
    }
    public static void Preorder(Node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        Preorder(root.left);
        Preorder(root.right);
    }
    public static void Postorder(Node root){
        if(root==null) return;
        Postorder(root.left);
        Postorder(root.right);
        System.out.print(root.val+" ");
    }
    public static int height(Node root){
        if(root==null) return 0;
        if (root.left==null && root.right==null) return 0; // leaf Node
        return 1 + Math.max(height(root.left),height(root.right));
    }

    // nth level printing
    public static void NthLevel(Node root, int n){
        if(root==null) return;
        if(n==1){
            System.out.print(root.val+" ");
            return;
        }
        NthLevel(root.left, n-1);
        NthLevel(root.right,n-1);
    }

    // Nth level using QUEUE
    public static void BFS(Node root){
        Queue<Node> q = new LinkedList<>();
        if(root!=null) q.add(root);
        while (q.size()>0){
            Node temp = q.peek();
            if(temp.left!=null) q.add(temp.left);
            if(temp.right!=null) q.add(temp.right);
            System.out.print(temp.val+" ");
            q.remove();
        }
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        Node a = new Node(2);
        Node b = new Node(3);
        root.left = a;
        root.right = b;
        Node c = new Node(4);
        Node d = new Node(5);
        a.left = c;
        a.right = d;
        Node e = new Node(6);
        Node f = new Node(7);
        b.left = e;
        b.right = f;
//        Preorder(root);
//        System.out.println();
//        Inorder(root);
//        System.out.println();
//        Postorder(root);
//        NthLevel(root,3);
//        int level = height(root) + 1;
//        for (int i =1;i<=level;i++){
//            NthLevel(root,i);
//            System.out.println();
//        }
        //BFS(root);
    }
}
