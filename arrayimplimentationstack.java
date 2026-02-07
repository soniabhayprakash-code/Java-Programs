public class arrayimplimentationstack {

    public static class Stack{
       private int[] arr = new int[5];
       private int idx = 0;
       void push(int val){
        if(idx==arr.length){
            System.out.println("--Stack is Full--");
            return;
        }
        else{
            arr[idx] = val;
            idx++;
        }
       }
       int peek(){
        if(idx==0){
            System.out.println("--Stack is Empty--");
            return -1;
        }
        return arr[idx-1];
       }
       int pop(){
        if(idx==0){
            System.out.println("--Stack is Empty--");
            return -1;
        }
        int temp = arr[idx-1];
        arr[idx-1] = 0;
        idx--;
        return temp;
       }
       void display(){
        System.out.print("[");
        for(int i=0;i<=idx-1;i++){
            if(i<idx-1){
                System.out.print(arr[i]+", ");
            }
            else{
                System.out.print(arr[i]);
            }
        }
        System.out.print("]");
        System.out.println();
       }
       int size(){
        return idx;
       }
       boolean isEmpty(){
        if(idx==0) return true;
        else return false;
       }
       boolean isFull(){
        if(idx==arr.length) return true;
        else return false;
       }
    }
    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(12);
        st.push(34);
        st.push(80);
        st.push(56);
        st.push(45);
        st.display();
        // System.out.println(st.size());
        // st.pop();
        // st.display();
        // System.out.println(st.peek());
        // st.display();
        // System.out.println(st.isFull());
    }
    
}
