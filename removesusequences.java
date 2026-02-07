import java.util.Stack;
public class removesusequences {

    public static int[] remove(int[] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            if(st.size()==0 || arr[i]!=st.peek()){
                st.push(arr[i]);
            }
            else if(arr[i]==st.peek()){
                    if(i==n-1 || arr[i]!=arr[i+1]){
                            st.pop();
                    }
            }
        }
        int[] res = new int[st.size()];
        for(int i=st.size()-1;i>=0;i--){
            res[i] = st.pop();
        }
        return res; 
    }
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,3,3,4,4,2,5,5,6,2};  // remove all the repeated elements.
        int[] res = remove(arr); // 1,2,6
        for(int i=0;i<res.length;i++){
            System.out.print(res[i]+" ");
        }
    }
    
}
