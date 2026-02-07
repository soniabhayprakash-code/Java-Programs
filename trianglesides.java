import java.util.Scanner;
public class trianglesides {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first side:");
        int p = sc.nextInt();
        System.out.print("Enter second side:");
        int q = sc.nextInt();
        System.out.print("Enter third side:");
        int r = sc.nextInt();
        if((p+q)>r && (q+r)>p && (r+p)>q){
            System.out.println("These sides is perfect for triangle.");
        }
        else{
            System.out.println("These sides is not perfect for triangle.");
        }
    }
    
}
