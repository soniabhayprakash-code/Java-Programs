import java.util.Scanner;
import java.util.Stack;
public class deletevalinstack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        st.push(54);
        st.push(44);
        st.push(76);
        st.push(14);
        st.push(90);
        st.push(24);
        st.push(56);
        st.push(62);
        System.out.println(st);
        System.out.print("Enter index for Deleting value: ");
        int idx = sc.nextInt();
        if(idx>=st.size() || idx<0){
            System.out.println("----Index is Wrong----");
        }
        else{
            Stack<Integer> temp = new Stack<>();
            for(int i=st.size()-1;i>idx;i--){
                int x = st.peek();
                temp.push(x);
                st.pop();
            }
            st.pop();
            while(temp.size()>0){
                int w = temp.peek();
                st.push(w);
                temp.pop();
            }
            System.out.print(st);
        }
    }
    
}
