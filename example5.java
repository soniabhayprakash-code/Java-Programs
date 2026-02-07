import java.util.Scanner;
public class example5 {
    public static void factor(int n,int fac){
        if(n==0) return;
        factor(n-1,fac);
        if(fac%n==0){
            System.out.print(n+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fac = n;
        factor(n,fac);
    }
    
}
