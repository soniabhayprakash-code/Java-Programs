import java.util.Scanner;
public class recursionSOD {

    static int sod(int n){
        if(n<=9 && n>=0){
            return n;
        }
        int ans = sod(n/10) + n%10;
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Sum of digits is "+sod(n));
    }
}
