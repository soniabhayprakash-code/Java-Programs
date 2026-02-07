import java.util.*;
public class queue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        q.add(2);
        q.add(8);
        q.add(6);
        q.add(4);  // (rear)--> 4 6 8 2 0 <--(front)
        System.out.println(q);
        // System.out.println(q.size());
        // q.remove();
        // System.out.println(q);
        // q.poll();
        // System.out.println(q);
        // System.out.println(q.element());
        // System.out.println(q.peek());
        Queue<Integer> helper = new ArrayDeque<>();
        while(q.size()>0){
            helper.add(q.poll());
        }
        System.out.println(helper);
        System.out.println(q);
    }
    
}
