public class treedatastructure1{
    public static class Node{
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data = data;
        }
    }
    public static int multi(Node root){
        if(root==null) return 1;
        return root.data*multi(root.left)*multi(root.right);
    }
    public static int minvalue(Node root){
        if(root==null) return Integer.MAX_VALUE;
        int a = root.data;
        int b = minvalue(root.left);
        int c = minvalue(root.right);
        return Math.min(a,Math.min(b,c));
    }
    public static int height(Node root){
        if(root==null) return 0;
        if(root.left==null && root.right==null) return 0;
        return 1 + Math.max(height(root.left),height(root.right));
    }
    public static int maxvalue(Node root){
        if(root==null) return Integer.MIN_VALUE;
        int a = root.data;
        int b = maxvalue(root.left);
        int c = maxvalue(root.right);
        return Math.max(a,Math.max(b,c));
    }
    public static int sumofvertices(Node root){
        if(root==null) return 0;
        return root.data + sumofvertices(root.left) + sumofvertices(root.right);
    }
    public static int size(Node root){
        if(root==null) return 0;
        return 1 + size(root.left) + size(root.right);
    }
    public static void preorder(Node root){
        if(root==null) return;
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void display(Node root){
        if(root==null) return;
        System.out.print(root.data+"--> ");
        if(root.left!= null) System.out.print(root.left.data+" ");
        else System.out.print("null ");
        if(root.right!=null) System.out.print(root.right.data+" ");
        else System.out.print("null");
        System.out.println();
        display(root.left);
        display(root.right);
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
        // display(root);    
        preorder(root);   
        System.out.println();
        System.out.println(size(root));    
        System.out.println(sumofvertices(root)); 
        System.out.println(maxvalue(root));  
        System.out.println(height(root)); 
        System.out.println(minvalue(root));  
        System.out.println(multi(root));                  
    }
}