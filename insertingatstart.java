public class insertingatstart {

    public static class Node{
        int data;
        Node next;
        public Node(int data){  // constructor.
            this.data = data;
        }
    }

    public static class linkedlist{
        Node head = null;
        Node tail = null;
        void insertAtstart(int val){
            Node temp = new Node(val);
            if(head==null){  // empty linked list.
                head = tail = temp;
            }
            else{  // non empty linked list.
                temp.next = head;
                head = temp;
            }
        }
        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
        }
    }
    public static void main(String[] args) {
        linkedlist Ll = new linkedlist();
        Ll.insertAtstart(1);
        Ll.insertAtstart(2);
        Ll.insertAtstart(3);
        Ll.insertAtstart(4);
        Ll.insertAtstart(5);
        Ll.display();
    }
    
}
