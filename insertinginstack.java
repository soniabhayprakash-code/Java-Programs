import java.util.Scanner;
import java.util.Stack;
public class insertinginstack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        st.push(6);
        st.push(8);
        st.push(2);
        st.push(5);
        st.push(9);
        System.out.println(st);
        System.out.print("Enter index and value: ");
        int idx = sc.nextInt();
        int val = sc.nextInt();
        Stack<Integer> temp = new Stack<>();
        while(st.size()>idx){
            int x = st.peek();
            temp.push(x);
            st.pop();
        }
        st.push(val);
        while(temp.size()>0){
            int y = temp.peek();
            st.push(y);
            temp.pop();
        }
        System.out.println(st);
    }
    
}
