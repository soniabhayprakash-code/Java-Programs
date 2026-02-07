import java.util.*;
public class designarray{

    public static int[] remove(int[] arr){
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        for(int i=0;i<arr.length;i++){
            if(st.size()==0 || st.peek()!=arr[i]){
                st.push(arr[i]);
            }
            else if(st.peek()==arr[i]){
                if(i==n-1 || arr[i]!=arr[i+1]){
                    st.pop();
                }
            }
        }
        int[] res = new int[st.size()];
        int m = res.length;
        for(int i=m-1;i>=0;i--){
            res[i] = st.pop();
        }
        return res;
    }
    public static void main(String[] args) {
        int[] arr1 = {1,1,2,2,2,3,4,4,5,6,7,8,8,8,9};
        int[] res = remove(arr1);
        for(int i=0;i<res.length;i++){
            System.out.print(res[i]+" ");
        }
    }
}