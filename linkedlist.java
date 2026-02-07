public class linkedlist {

    public static void recursivedisplay(Node head){
        if(head==null) return;
        System.out.print(head.data+" ");
        recursivedisplay(head.next);
        // System.out.print(head.data+" ");  for displaying reverse linked list
    }

    public static void display(Node head){
        Node temp = head;
        while(temp!=null){   // best way for displaying linked list(no requirement of node size)
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }

    public static class Node{
        int data;  // value of node
        Node next; // address of next node
        public Node(int data){  // constructor 
            this.data = data;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(15);
        Node b = new Node(10);
        Node c = new Node(45);
        Node d = new Node(95);
        Node e = new Node(64);
        Node f = new Node(45);
        a.next = b;  // 15-->10 45 95 64 45
        b.next = c;  // 15-->10--> 45 95 64 45
        c.next = d;  // 15-->10--> 45--> 95 64 45
        d.next = e;  // 15-->10--> 45--> 95--> 64 45
        e.next = f;  // 15-->10--> 45--> 95--> 64--> 45
        // System.out.println(a.data);
        // System.out.println(a.next.data);
        // System.out.println(a.next.next.data);
        // System.out.println(a.next.next.next.data);
        // System.out.println(a.next.next.next.next.data);
        // System.out.println(a.next.next.next.next.next.data);
        display(a);
        System.out.println();
        recursivedisplay(a); 
    }
}
