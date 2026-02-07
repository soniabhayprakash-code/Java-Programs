import java.util.Stack;
public class nextgreaterelementsinStack {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        int n = arr.length;
        int[] res = new int[n]; 
        Stack<Integer> st = new Stack<>();
        res[n-1] = -1;
        st.push(arr[n-1]);
        for(int i=n-2;i>=0;i--){
            while(st.peek()<arr[i] && st.size()>0){
                st.pop();
            }
            if(st.size()==0){
                res[i] = -1;
            }
            else{
                res[i] = st.peek();
                st.push(arr[i]);
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for(int i=0;i<n;i++){
            System.out.print(res[i]+" ");
        }
    }
    
}
