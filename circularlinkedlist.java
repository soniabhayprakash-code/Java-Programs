public class circularlinkedlist {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }
    public static void display(Node head){
        Node temp = head.next;
        System.out.print(head.data+" ");
        while(temp!=head){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(34);
        Node c = new Node(12);
        Node d = new Node(89);
        Node e = new Node(67);
        Node f = new Node(48);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f; // 10-->34-->12-->89-->67-->48
        f.next = a;
        display(a);
    }
    
}
