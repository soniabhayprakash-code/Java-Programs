import java.util.Scanner;
public class numbersystem{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Binary number:");
        int bin_num = sc.nextInt();
        int ans = 0;
        int pow = 1;
        while(bin_num>0){
            int unit_digit = bin_num % 10;
            ans += (unit_digit*pow);
            bin_num = bin_num/10;
            pow *=2;

        }
        System.out.print("decimal value is:"+ans);
    }
}