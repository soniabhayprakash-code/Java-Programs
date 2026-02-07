public class circularQueueusingarray {

    public static class Queue{
        int front = -1;
        int rear = -1;
        int size = 0;
        int[] arr = new int[10];
        public void add(int val){
            if(size==arr.length){
                System.out.print("Queue is Full");
                return;
            }
            else if(size==0){
                front = rear = 0;
                arr[0] = val;
            }
            else if(rear<arr.length-1){
                arr[++rear] = val;
            }
            else if(rear==arr.length-1){
                rear = 0;
                arr[0] = val;
            }
            size++;
        }
        public int remove(){
            if(size==0){
                System.out.println("Queue is Empty");
                return -1;
            }
            else{
                int val = arr[front];
                if(front==arr.length-1) front = 0;
                front++;
                size--;
                return val;
            }
        }
        public int peek(){
            if(size==0){
                System.out.println("Queue is Empty");
                return -1;
            }
            else{
                return arr[front];
            }
        }
        public void display(){
            if(size==0){
                System.out.println("Queue is Empty");
            }
            else if(front<=rear){
                for(int i = front;i<=rear;i++){
                    System.out.print(arr[i]+" ");
                }
            }
            else{
                for(int i = front;i<=arr.length-1;i++){
                    System.out.print(arr[i]+" ");
                }
                for(int i=0;i<=rear;i++){
                    System.out.print(arr[i]+" ");
                }
            }
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.display();
        q.add(12);
        q.add(45);
        q.add(67);
        q.add(23);
        q.add(68);
        q.add(19);
        q.display();
        System.out.println();
        System.out.println(q.size);
        System.out.println();
        q.remove();
        q.display();
        System.out.println();
        System.out.println(q.size);
    }
    
}
