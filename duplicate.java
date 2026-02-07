public class duplicate{

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }
    public static Node deleteduplicate(Node head){
        Node temp = head;
        while(temp!=null && temp.next!=null){
            if(temp.data==temp.next.data){
                temp.next = temp.next.next;
            }
            if(temp.next==null) return head;
            if(temp.data!=temp.next.data){
                temp = temp.next;
            }
        }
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
        Node a = new Node(1);
        Node b = new Node(1);
        Node c = new Node(2);
        Node d = new Node(3);
        Node e = new Node(3);
        Node f = new Node(4);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f; // 1-->1-->2-->3-->3-->4
        display(a);
        System.out.println();
        Node x = deleteduplicate(a);
        display(x);
    }
}