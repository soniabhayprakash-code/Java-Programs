import java.util.*;
public class example4 {
    public static void table(int n,int a){
        if(a==0) return;
        table(n,a-1);
        System.out.print(n*a+" ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        table(n,10);
    }
}