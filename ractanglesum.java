import java.util.Scanner;
public class ractanglesum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the Array: ");
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        System.out.println("\nEnter the Array elements:");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.print("\nEnter value r1/c1 and r2/c2: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        int sum = 0;
        for(int i=r1;i<=r2;i++){
            for(int j=c1;j<=c2;j++){
                sum += arr[i][j];
            }
        }
        System.out.print("\nSum of elements is: "+sum);
    }
    
}
