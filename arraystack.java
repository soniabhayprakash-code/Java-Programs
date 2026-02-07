import java.util.Stack;
public class arraystack {

    public static void displayreverse(Stack<Integer> s){  // display reverse by using recursion.
        if(s.size()==0) return;
        int top = s.pop();
        System.out.print(top+" ");
        displayreverse(s);
        s.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(34);
        st.push(50);
        st.push(89);
        st.push(23);
        st.push(78);
        int n = st.size();
        int[] arr = new int[n];
        for(int i=n-1;i>=0;i--){  // storing the elements in the array.
            int w = st.peek();
            arr[i] = w;
            st.pop();
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
            st.push(arr[i]);  // restoring the elements in the stack.
        }
        System.out.println();
        System.out.print(st);
        System.out.println();
        displayreverse(st);
    }
    
}
