public class Doublylinkedlist {

    public static class Node{
        int data;
        Node next;
        Node prev;
        public Node(int data){
            this.data = data;
        }
    }
    public static void displaybyanynode(Node node){
        // found out head of the linked list.
        Node temp = node;
        while(temp.prev!=null){
            temp = temp.prev;
        }
        // temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
    public static void revdisplay(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.prev;
        }
    }
    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
    public static void insertAthead(Node head,int val){
        Node node = new Node(val);
        node.next = head;
        head.prev = node;
        node = head;
    }
    public static void insertAttail(Node tail,int val){
        Node node = new Node(val);
        tail.next = node;
        node.prev = tail;
        tail = node;
    }
    public static void insertAtidx(Node head,int idx,int val){
        Node temp = head;
        Node node = new Node(val);
        for(int i=1;i<idx;i++){
            temp = temp.next;
        }
        temp.next.prev = node;
        node.prev = temp;
        node.next = temp.next;
        temp.next = node;
    }
    public static void deleteAtidx(Node head,int idx){
        Node temp = head;
        for(int i=1;i<idx;i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        temp.next.prev = temp;
    }
    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(4);
        Node c = new Node(2);
        Node d = new Node(1);
        Node e = new Node(5);
        Node f = new Node(6);
        a.prev = null;
        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;
        e.next = f;
        f.prev = e;
        f.next = null;
        // display(a);
        // System.out.println();
        // revdisplay(f);
        // displaybyanynode(d);
        // insertAthead(a, 10);
        // System.out.println();
        // displaybyanynode(e);
        // insertAttail(f, 12);
        // System.out.println();
        // displaybyanynode(c);
        // System.out.println();
        insertAtidx(a, 3, 50);
        displaybyanynode(e);
        System.out.println();
        deleteAtidx(a, 3);
        displaybyanynode(e);
    }
    
}
