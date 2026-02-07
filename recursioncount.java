import java.util.Scanner;
public class recursioncount {

    static int countofdigits(int n){
        if(n<=9 && n>=0){
            return 1;
        }
        int ans = countofdigits(n/10) + 1;
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Number of digits is "+countofdigits(n));
    }
}