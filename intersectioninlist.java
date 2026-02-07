public class intersectioninlist {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }
    public static Node intersection(Node head1,Node head2){
        Node temp1 = head1;
        Node temp2 = head2;
        int m = size(temp1);
        int n = size(temp2);
        temp1 = head1;
        temp2 = head2;
        if(m>n){
            for(int i=1;i<=m-n;i++){
                temp1= temp1.next;
            }
        }
        else{
            for(int i=1;i<=n-m;i++){
                temp2= temp2.next;
            }
        }
        while(temp1!=temp2){
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        return temp1;
    }
    public static int size(Node head){
        Node temp = head;
        int count = 0;
        while(temp!=null){
            count++;
            temp = temp.next;
        }
        return count;
    }
    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(100);  // head1
        Node b = new Node(13);
        Node c = new Node(4);
        Node d = new Node(5);
        Node e = new Node(12);
        Node f = new Node(10);
        Node g = new Node(7);    // tail
        Node x = new Node(90);  // head2
        Node y = new Node(9);
        a.next = b;  // 100-->13
        b.next = c;  // 100-->13-->4
        x.next = y;  // 90-->9
        y.next = c;  // 90-->9-->4-->5-->12-->10 list2
        c.next = d;  // 100-->13-->4-->5
        d.next = e;  // 100-->13-->4-->5-->12
        e.next = f;  // 100-->13-->4-->5-->12-->10
        f.next = g;  // 100-->13-->4-->5-->12-->10-->7 list1
        display(a);
        System.out.println();
        display(x);
        System.out.println();
        Node A = intersection(a, x);
        System.out.println(A.data);
    }
}
