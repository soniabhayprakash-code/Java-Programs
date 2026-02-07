public class treedatastructure{

    public static class Node{
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static class Binarytree{
        static int idx = -1;
        public static Node builtTree(int nodes[]){
            idx++;
            if(idx >= nodes.length || nodes[idx]==-1){
                return null;
            }
            Node newnode = new Node(nodes[idx]);
            newnode.left = builtTree(nodes);
            newnode.right = builtTree(nodes);
            return newnode; 
        }
    }
    public static void main(String[] args) {
        int nodes[] = {1,3,5,-1,1,-1,-1,4,7,8,-1,-1,8,5};
        Binarytree tree = new Binarytree();
        Node root = tree.builtTree(nodes);
        System.out.println(root.data);
    }
}