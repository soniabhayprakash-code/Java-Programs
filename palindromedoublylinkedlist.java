public class palindromedoublylinkedlist {

    public static class Node{
        int data;
        Node next;
        Node prev;
        public Node(int data){
            this.data = data;
        }
    }
    public static void displayByany(Node node){
        while(node.prev!=null){
            node = node.prev;
        }
        Node temp = node;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
    public static boolean ispalindrome(Node head){
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        Node p1 = head;
        Node p2 = temp;
        while(p1!=p2){
            if(p1.data!=p2.data) return false;
            p1 = p1.next;
            p2 = p2.prev;
        }
        return true;
    }
    public static void sumnode(Node head,int target){
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        Node p1 = head;
        Node p2 = temp;
        while(p1.data<p2.data){
            if((p1.data+p2.data)==target){
                System.out.print(p1.data+" "+p2.data);
                return;
            }
            if((p1.data+p2.data)>target){
                p2 = p2.prev;
            }
            if((p1.data+p2.data)<target){
                p1 = p1.next;
            }
        }
    }
    public static void main(String[] args) {
        Node a = new Node(7);
        Node b = new Node(10);
        Node c = new Node(24);
        Node d = new Node(58);
        Node e = new Node(90);
        a.prev = null;
        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;
        e.next = null;
        displayByany(e);
        System.out.println();
        // System.out.print(ispalindrome(a));
        sumnode(a, 34);
    }
    
}
