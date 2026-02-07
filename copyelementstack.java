import java.util.Scanner;
import java.util.Stack;
public class copyelementstack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();  // st
        int n;
        System.out.println("Enter number of elements.");
        n = sc.nextInt();
        System.out.println("Enter the elements.");
        for(int i=1;i<=n;i++){
            int x = sc.nextInt();
            st.push(x);
        }
        Stack<Integer> cst = new Stack<>();  // copy of st
        while(st.size()>0){
            int y = st.peek();
            cst.push(y);
            st.pop();
        }
        Stack<Integer> cocst = new Stack<>();  // copy of copy st
        while(cst.size()>0){
            int w = cst.peek();
            cocst.push(w);
            cst.pop();
        }
        System.out.println(cocst);
    }
}
