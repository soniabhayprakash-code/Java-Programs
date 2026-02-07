import java.util.Scanner;
public class findGCD {

    static int gcd(int a,int b){
        while(a % b != 0){
            int rem = a % b;
            a = b;
            b = rem;
        }
        return b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.print("\nGCD is: "+gcd(a, b));
    }
}
