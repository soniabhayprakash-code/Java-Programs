public class mergetwosortedlist {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }
    public static Node mergelists(Node head1,Node head2){
        Node temp1 = head1;
        Node temp2 = head2;
        Node head = new Node(0);
        Node temp = head;
        while(temp1!=null && temp2!=null){
            if(temp1.data<temp2.data){
                temp.next = temp1;
                temp = temp1;
                temp1 = temp1.next;
            }
            else{
                temp.next = temp2;
                temp = temp2;
                temp2 = temp2.next;
            }
        }
        if(temp1!=null){
            temp.next = temp1;
        }
        else{
            temp.next = temp2;
        }
        return head.next;
    }
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(3);
        Node c = new Node(5);
        Node d = new Node(7);
        Node w = new Node(2);
        Node x = new Node(4);
        Node y = new Node(6);
        Node z = new Node(8);
        a.next = b;
        b.next = c;
        c.next = d; // 1-->3-->5-->7 list1
        w.next = x;
        x.next = y;
        y.next = z; //2-->4-->6-->8 list2
        Node X = mergelists(a, w);
        while(X!=null){
            System.out.print(X.data+" ");
            X = X.next; 
        }
    }
}
