import java.util.*;
public class PreInPostTraversalInTree {
    public static class Node{
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data = data;
        }
    }
    public static void postorder(Node root){
        if(root==null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+" ");
    }
    public static void inorder(Node root){
        if(root==null) return;
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static void preorder(Node root){
        if(root==null) return;
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void main(String[] args) {
        Node root = new Node(5);
        Node a = new Node(7); 
        Node b = new Node(9);    
        root.left = a;
        root.right = b;
        Node c = new Node(3);  
        a.left = c;
        Node d = new Node(1); 
        Node e = new Node(6);
        c.left = d;
        c.right = e;
        Node f = new Node(2);
        Node g = new Node(4);
        b.left = f;
        b.right = g;
        Node h = new Node(8);
        g.right = h;
        preorder(root);
        System.out.println();
        inorder(root);
        System.out.println();
        postorder(root);
    }
}
