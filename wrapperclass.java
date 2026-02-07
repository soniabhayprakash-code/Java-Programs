import java.util.ArrayList;

public class wrapperclass {
    public static void main(String[] args) {
        // Integer i = Integer.valueOf(4);
        // System.out.println(i);
        // Float j = Float.valueOf(4.3f);
        // System.out.println(j);
        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(5);
        l1.add(3);
        l1.add(2);
        l1.add(0);
        l1.add(7);
        l1.add(8);
        System.out.println(l1.get(1));
        for(int i=0;i<l1.size();i++){
            System.out.print(l1.get(i)+"\t");
        }
        System.out.print("\n"+l1);
        l1.add(1,100);
        System.out.print("\n"+l1);
        l1.set(2,1000);
        System.out.print("\n"+l1);
        l1.remove(2);
        System.out.print("\n"+l1);
        l1.remove(Integer.valueOf(8));
        System.out.print("\n"+l1);
        boolean ans = l1.contains(Integer.valueOf(12));
        System.out.print("\n"+ans);
    }
}
