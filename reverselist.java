public class reverselist {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }
    public static Node reversedisplay(Node head){
        Node curr = head;
        Node prev = null;
        Node after = null;
        while(curr!=null){
            after = curr.next;
            curr.next = prev;
            prev = curr;
            curr = after;
        }
        return prev;
    }
    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(34);
        Node b = new Node(23);
        Node c = new Node(76);
        Node d = new Node(89);
        Node e = new Node(45);
        Node f = new Node(63);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        display(a);
        System.out.println();
        Node x = reversedisplay(a);
        display(x);
    }
}
