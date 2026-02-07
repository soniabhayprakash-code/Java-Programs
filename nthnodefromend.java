public class nthnodefromend {

    public static Node Nthnode1(Node head,int n){
        int size = 0;
        Node temp = head;
        while(temp!=null){
            size++;
            temp = temp.next;
        }
        int a = size-n+1;
        temp = head;
        // ath node from start.
        for(int i=1;i<=a-1;i++){
            temp = temp.next;
        }
        return temp;
    }

    public static Node Nthnode2(Node head,int n){
        Node slow = head;
        Node fast = head;
        for(int i=1;i<=n;i++){
            fast = fast.next;
        }
        while (fast!=null) {
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(100);
        Node b = new Node(13);
        Node c = new Node(3);
        Node d = new Node(5);
        Node e = new Node(12);
        Node f = new Node(10); // 100-->13-->3-->5-->12-->10
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        Node temp = a;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
        Node x = Nthnode1(a,5);
        Node y = Nthnode2(a,5); // using traverse in single time.
        System.out.println(x.data);
        System.out.print(y.data);
    }
}
