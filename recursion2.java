import java.util.Scanner;
public class recursion2 {

    static int factorial(int n){
        if(n==0){
            return 1;
        }
        int smallans = factorial(n-1);
        int ans = n*smallans;
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print("factorial of this number is "+factorial(n));
    }
}
