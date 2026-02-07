import java.util.Scanner;
public class multiplerecursion {

    static void multiple(int n,int m){
        if(m==1){ 
            System.out.print(n+" ");
            return;
        }
        multiple(n,m-1);
        System.out.print(n*m+" ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        System.out.print("\nEnter multiples: ");
        int m = sc.nextInt();
        System.out.println("\n"+m+" Multiples of this number is");
        multiple(n, m);
    }
}
