import java.util.Stack;
public class basicsofstacks {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        System.out.println(st);
        System.out.println(st.isEmpty());
        st.push(12);
        st.push(20);
        st.push(56);
        st.push(78);
        st.push(15);
        System.out.println(st.peek());
        System.out.println(st);
        st.pop(); // remove the upper element.
        System.out.println(st);
        System.out.println("Size is: "+st.size());
        while(st.size()>1){ // printing the first element.
            st.pop();
        }
        System.out.println(st.peek());
        System.out.println(st);
        System.out.println(st.isEmpty());
    }
    
}
