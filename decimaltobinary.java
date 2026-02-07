import java.util.Scanner;
public class decimaltobinary {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Decimal number:");
        int n = sc.nextInt();
        int ans = 0;
        int pow = 1;
        while(n>0){
            int remender = n % 2;
            ans = ans + (remender*pow);
            n = n/2;
            pow = pow*10;
        }
        System.out.print("Binary value is:"+ans);
    }
    
}
