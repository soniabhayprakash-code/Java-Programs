public class circularQueueusingLinkedlist {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }

    public static class Queue{
        Node head = null;
        Node tail = null;
        int size = 0;
        public void add(int val){
            Node temp = new Node(val);
            if(size==0){
                head = tail = temp;
            }
            else{
                tail.next = temp;
                tail = temp;
                tail.next = head;
            }
            size++;
        }
        public int remove(){
            int temp = head.data;
            if(size==0){
                System.out.println("Queue is Empty");
                return -1;
            }
            else{
                head = head.next;
                tail.next = head;
            }
            size--;
            return temp;
        }
        public int peek(){
            if(size==0){
                System.out.println("Queue is Empty");
                return -1;
            }
            else{
                return head.data;
            }
        }
        public void display(){
            if(size==0){
                System.out.println("Queue is Empty");
            }
            else{
                Node temp = head;
                int range = size;
                while(range>0){
                    System.out.print(temp.data+" ");
                    temp = temp.next;
                    range--;
                }
            }
        }
        public boolean isEmpty(){
            if(size==0) return true;
            else return false;
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.display();
        q.add(18);
        q.add(14);
        q.add(16);
        q.add(15);
        q.add(12);
        q.display();
        System.out.println();
        System.out.println(q.size);
        q.remove();
        q.display();
        System.out.println();
        System.out.println(q.peek());
        System.out.println(q.isEmpty());
    }
    
}
