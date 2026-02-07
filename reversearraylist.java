import java.util.ArrayList;
import java.util.Collections;
public class reversearraylist {
    public static void main(String[] args) {
        ArrayList<Integer> l = new ArrayList<>();
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        l.add(5);
        l.add(6);
        l.add(7);
        l.add(8);
        l.add(9);
        l.add(10);
        System.out.println(l);
        for(int i=l.size()-1;i>=0;i--){
            System.out.print(l.get(i)+" ");
        }
        Collections.reverse(l);
        System.out.print("\n"+l);
    }
}
