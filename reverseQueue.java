import java.util.*;
public class reverseQueue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        System.out.println(q);
        Stack<Integer> st = new Stack<>();
        int range1 = q.size();
        while(range1>0){
            int x = q.remove();
            st.push(x);
            range1--;
        }
        int range2 = st.size();
        while(range2>0){
            int y = st.pop();
            q.add(y);
            range2--;
        }
        System.out.println(q);

    }
    
}
