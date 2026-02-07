public class cyclelinkedlistpoint {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }
    public static Node cyclepoint(Node head){
        Node slow = head;
        Node fast = head;
        while(fast!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast) break;
        }
        Node temp = head;
        while(temp!=slow){
            slow = slow.next;
            temp = temp.next;
        }
        return slow;
    }
    public static void main(String[] args) {
        Node a = new Node(12);
        Node b = new Node(14);
        Node c = new Node(16);
        Node d = new Node(18);
        Node e = new Node(10);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e; // 12-->14-->16-->18-->10
        e.next = b;
        Node x = cyclepoint(a);
        System.out.println(x.data);
    }
    
}
