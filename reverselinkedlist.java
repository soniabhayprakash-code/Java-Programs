public class reverselinkedlist {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }
    public static Node reversedisplay(Node head){
        if(head.next==null) return head;
        Node newhead = reversedisplay(head.next);
        head.next.next = head;
        head.next = null;
        return newhead;
    }
    public static void display(Node head){
        if(head==null) return; // base case
        System.out.print(head.data+" "); // self work
        display(head.next); // recursive work
    }
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = null;  // 1-->2-->3-->4-->5-->null
        display(a);
        System.out.println();
        Node A = reversedisplay(a);
        display(A);
    }
    
}
