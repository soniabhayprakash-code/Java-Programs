public class implimentQueueusingArray {

    public static class Queue{
        int front = -1;
        int rear = -1;
        int size = 0;
        int[] arr = new int[5];
        public void add(int val){
            if(rear==arr.length-1){
                System.out.println("Queue is Full");
                return;
            }
            if(front==-1){
                front=rear=0;
                arr[0] = val;
            }
            else{
                arr[++rear] = val;
            }
            size++;
        }
        public int remove(){
            if(size==0){
                System.out.println("Queue is Empty");
                return -1;
            }
            front++;
            size--;
            return arr[front-1];
        }
        public int peek(){
            if(size==0){
                System.out.println("Queue is Empty");
                return -1;
            }
            return arr[front];
        }
        public boolean isEmpty(){
            if(size==0) return true;
            else return false;
        }
        public void display(){
            if(size==0){
                System.out.println("Queue is Empty");
                return;
            }
            else{
                for(int i=front;i<=rear;i++){
                    System.out.print(arr[i]+" ");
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
        q.display();
    }
    
}
