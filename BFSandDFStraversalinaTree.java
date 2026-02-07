import java.util.*;
public class BFSandDFStraversalinaTree {
    public static class Node{
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data = data;
        }
    }
    // public static void DFS(Node root){
    //     Stack<Node> st = new Stack<>();
    //     if(root!=null) st.push(root);
    //     while(st.size()>0){
    //         Node temp = st.peek();
    //         if(temp.left!=null) st.push(temp.left);
    //         if(temp.right!=null) st.push(temp.right);
    //         System.out.print(temp.data+" ");
    //         st.pop();
    //     }
    // }
    public static void BFS(Node root){
        Queue<Node> q = new LinkedList<>();
        if(root!=null) q.add(root);
        while(q.size()>0){
            Node temp = q.peek();
            if(temp.left!=null) q.add(temp.left);
            if(temp.right!=null) q.add(temp.right);
            System.out.print(temp.data+" ");
            q.remove();
        }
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
        BFS(root);
        System.out.println();
        // DFS(root);
    }
    
}
