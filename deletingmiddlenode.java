public class deletingmiddlenode {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }
    public static Node deletemiddle(Node head){
        Node slow = head;
        Node fast = head;
        while(fast.next.next!=null && fast.next.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;
        return head;
    }
    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(12);
        Node b = new Node(13);
        Node c = new Node(45);
        Node d = new Node(46);
        Node e = new Node(78);
        Node f = new Node(79);
        Node g = new Node(90);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = g;  // 12-->13-->45-->46-->78-->79-->90
        display(a);
        System.out.println();
        deletemiddle(a);
        display(a);
    }
    
}
