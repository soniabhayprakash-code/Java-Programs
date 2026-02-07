import java.util.Scanner;
public class recursion{

    static void printincreasing(int n){
        if(n==1){
            System.out.print(n+" ");
            return;
        }
        printincreasing(n-1);
        System.out.print(n+" ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printincreasing(n);
    }
}