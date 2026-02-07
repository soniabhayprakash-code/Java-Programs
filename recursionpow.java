import java.util.Scanner;
public class recursionpow {

    static int pow(int n,int m){
        if(m==0){
            return 1;
        }
        int ans = pow(n,m-1)*n;
        return ans;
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