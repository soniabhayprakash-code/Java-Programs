public class middleoflinkedlist {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }
    public static Node middle(Node head){
        Node slow = head;
        Node fast = head;
        while(fast.next!=null && fast!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e; 
        display(a);
        System.out.println();
        Node x = middle(a);
        System.out.print(x.data);
    }
    
}
