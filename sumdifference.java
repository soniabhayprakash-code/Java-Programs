import java.util.Scanner;
public class sumdifference {

    static int sumdifference(int n){
        if(n==0){
            return 0;
        }
        if(n%2==0){
            return sumdifference(n-1) - n;
        }
        else{
            return sumdifference(n-1) + n;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Result: "+sumdifference(n));
    }
}
