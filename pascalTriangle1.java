import java.util.*;
public class pascalTriangle1 {
    public static int fac(int a){
        if(a==0) return 1;
        return a * fac(a-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0;i<n;i++){
            List<Integer> ans = new ArrayList<>();
            for(int j=0;j<=i;j++){
                int icj = fac(i)/(fac(j)*fac(i-j));
                ans.add(icj);
            }
            result.add(ans);
        }
        System.out.println(result);
    }
    
}
