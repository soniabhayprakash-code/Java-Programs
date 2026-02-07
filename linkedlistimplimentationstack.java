public class linkedlistimplimentationstack {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }
    public static class Stack{
        private Node head;
        private int size = 0;
        void push(int val){
            Node temp = new Node(val);
            temp.next = head;
            head = temp;
            size++;
        }
        void displayrec(Node node){
            if(node==null) return;
            displayrec(node.next);
            System.out.print(node.data+" ");
        }
        void display(){
            displayrec(head);
            System.out.println();
        }
        void revdisplay(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp = temp.next;
                }
            System.out.println();
        }
        int size(){
            return size;
        }
        int pop(){
            if(head==null){
                System.out.println("--Stack is Empty--");
                return -1;
            }
            int x = head.data;
            head = head.next;
            size--;
            return x;
        }
        int peek(){
            if(head==null){
                System.out.println("--Stack is Empty--");
                return -1;
            }
            return head.data;
        }
        boolean isEmpty(){
            if(size==0) return true;
            else return false;
        }
    }
    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(89);
        st.push(90);
        st.push(45);
        st.push(78);
        st.push(39);
        st.display();
        System.out.println(st.size());
        st.pop();
        st.display();
        System.out.println(st.isEmpty());
        System.out.println(st.peek());
        System.out.println(st.size());
    }
    
}
