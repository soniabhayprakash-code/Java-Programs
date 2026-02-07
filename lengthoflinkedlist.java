public class lengthoflinkedlist {

    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }

    public static int length(Node head){
        int count = 0;
        while(head!=null){
            count++;
            head = head.next;
        }
        return count;
    }

    public static class Node{
        int data;  // value of the node.
        Node next; // address of the next node.
        public Node(int data){
            this.data = data;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(12);
        Node b = new Node(34);
        Node c = new Node(56);
        Node d = new Node(78);
        Node e = new Node(32);
        Node f = new Node(98);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        display(a);
        System.out.print("\nLength of Linked list is: ");
        System.out.print(length(a));
    }
    
}
