import java.util.*;
public class pascalTriangle2 {
    public static long fac(long a){
        if(a==0) return 1;
        return a * fac(a-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> ans = new ArrayList<>();
            for(int j=0;j<=n;j++){
                long icj = fac(n)/(fac(j)*fac(n-j));
                ans.add((int)icj);
            }
        System.out.println(ans);
    }
}
