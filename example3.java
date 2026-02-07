import java.util.Scanner;
public class example3 {
    public static void gp(int n,int a){
        if(n==0) return;
        System.out.print(a+" ");
        gp(n-1,a*2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        gp(n,1);
    }
    
}
