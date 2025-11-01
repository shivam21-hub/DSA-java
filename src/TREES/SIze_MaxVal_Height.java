package TREES;

public class SIze_MaxVal_Height {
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

//    public static void preorder(Node root){
//        if(root==null) return;
//        System.out.print(root.val+" ");
//        preorder(root.left);
//        preorder(root.right);
//    }

    public static int sum(Node root){
        if(root==null) return 0;
        return root.val + sum(root.left) + sum(root.right);
    }
    public static int product(Node root){
        if(root==null) return 1;
        return root.val * product(root.right) * product(root.left);
    }
    public static int size(Node root){
        if(root==null) return 0;
        return 1 + size(root.left) + size(root.right);
    }

    public static int Max(Node root){
        if(root==null) return Integer.MIN_VALUE;
        return Math.max(root.val,Math.max(Max(root.left),Max(root.right)));
    }
    public static int Min(Node root){
        if(root==null) return Integer.MAX_VALUE;
        return Math.min(root.val,Math.min(Min(root.left),Min(root.right)));
    }
    public static int Height(Node root){
        if(root==null) return 0;
        if (root.left==null && root.right==null) return 0; // leaf Node
        return 1 + Math.max(Height(root.left),Height(root.right));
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
        b.right = e;
        b.left = f;
        System.out.println(size(root));
        System.out.println(sum(root));
        System.out.println(Max(root));
        System.out.println(Height(root));
        System.out.println(product(root));
        System.out.println(Min(root));
    }
}
