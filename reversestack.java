import java.util.Stack;
public class reversestack {

    public static void insertAtend(Stack<Integer> s,int t){
        if(s.size()==0){
            s.push(t);
            return;
        }
        int temp = s.pop();
        insertAtend(s, t);
        s.push(temp);
    }

    public static void reverse(Stack<Integer> s){
        if(s.size()==1) return;
        int temp = s.pop();
        reverse(s);
        insertAtend(s,temp);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(12);
        st.push(67);
        st.push(90);
        st.push(45);
        st.push(23);
        st.push(78);
        System.out.println(st);
        reverse(st);
        System.out.println(st);

    }
    
}
