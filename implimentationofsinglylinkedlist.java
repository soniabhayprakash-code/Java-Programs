public class implimentationofsinglylinkedlist {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }

    public static class linkedlist{
        Node head = null;
        Node tail = null;
        void insertAtend(int val){
            Node temp = new Node(val);
            if(head==null){
                head = temp;
            }
            else{
                tail.next = temp;
            }
            tail = temp;
        }
        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp = temp.next;
            } 
        }
        int size(){
            int count = 0;
            Node temp = head;
            while(temp!=null){
                count++;
                temp = temp.next;
            }
            return count;
        }
    }
    public static void main(String[] args) {
        linkedlist Ll = new linkedlist();
        Ll.insertAtend(12);
        Ll.insertAtend(24);
        Ll.insertAtend(48);
        Ll.insertAtend(50);
        Ll.insertAtend(45);
        Ll.insertAtend(78);
        Ll.insertAtend(68);
        Ll.display();
        System.out.println();
        System.out.print("Size "+Ll.size());
    }
}
