public class implimentationofQueueusinglinkedlist {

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
            }
            size--;
            return temp;
        }
        public int peek(){
            if(size==0){
                System.out.println("Queue is Empty");
                return -1;
            }
            return head.data;
        }
        public void display(){
           if(size==0){
            System.out.println("Queue is Empty");
            return;
           }
           else{
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp = temp.next;
                }
           }
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.display();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.add(60);
        q.display();
        q.remove();
        System.out.println();
        q.display();
    }
    
}
