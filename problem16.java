import java.util.Scanner;
public class problem16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array size: ");
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        System.out.println("\nEnter elements of the Array:");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.print("\nEnter value of row and colum(r1/c1 and r2/c2): ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        System.out.println("\nResult:");
        for(int i=r1;i<=r2;i++){
            for(int j=c1;j<=c2;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        } 
    }
}