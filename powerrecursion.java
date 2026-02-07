import java.util.Scanner;
public class powerrecursion{

    static int pow(int n,int m){
        if(m==0) return 1;
        int smallans = pow(n,m/2);
        if(m%2==0) return smallans*smallans;
        else return n*smallans*smallans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        System.out.print("\nEnter power: ");
        int m = sc.nextInt();
        System.out.print("\nResult: "+pow(n,m));
    }
}