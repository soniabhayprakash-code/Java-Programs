public class insertingatanyidx {

    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
        }
    }

    public static class linkedlist {
        Node head = null;
        Node tail = null;
        void insertingAt(int idx,int val){
            Node temp = new Node(val);
            Node tem = head;
            if(idx==size()){
                insertingAtend(val);
                return;
            }
            else if(idx==0){
                inserrtingAtstart(val);
                return;
            }
            else if(idx<0 || idx>size()){
                System.out.print("Wrong index");
                return;
            }
            for(int i=1;i<=idx-1;i++){
                tem = tem.next;
            }
            temp.next = tem.next;
            tem.next = temp;
        }
        int getAt(int idx){
            Node temp = head;
            if(idx<0 || idx>size()){
                System.out.print("Wrong index ");
                return -1;
            }
            for(int i=1;i<=idx;i++){
                temp = temp.next;
            }
            return temp.data;
        }
        void deleteAt(int idx){
            Node temp = head;
            if(idx==0){
                head = head.next;
                return;
            } 
            for(int i=1;i<=idx-1;i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
            tail = temp;
        }
        void insertingAtend(int val){
            Node temp = new Node(val);
            if(head==null){
                head = temp;
            }
            else{
                tail.next = temp;
            }
            tail = temp;
        }
        void inserrtingAtstart(int val){
            Node temp =  new Node(val);
            if(head==null){
                head = tail = temp;
            }
            else{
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
        int size(){
            Node temp = head;
            int count = 0;
            while(temp!=null){
                count++;
                temp = temp.next;
            }
            return count;
        }
    }
    public static void main(String[] args) {
        linkedlist Ll = new linkedlist();
        Ll.insertingAtend(12);
        Ll.insertingAtend(22);
        Ll.insertingAtend(52);
        Ll.insertingAtend(18);
        Ll.insertingAtend(14);
        Ll.insertingAtend(79);
        Ll.display();
        System.out.println();
        // System.out.print(Ll.getAt(9));
        Ll.deleteAt(0);
        Ll.display();
    }
}
