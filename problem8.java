import java.util.Scanner;
public class problem8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the Array: ");        
        int n = sc.nextInt();
        int m = n + 1;
        int[] arr = new int[m];
        System.out.println("\nEnter "+n+" elements:");
        for(int i=1;i<m;i++){
            arr[i] = sc.nextInt();
        }
        for(int i=1;i<m;i++){
            arr[i] = arr[i-1] + arr[i];
        }
        System.out.println("\nEnter range from l to r:");
        int l = sc.nextInt();
        int r = sc.nextInt();
        int ans = arr[r] - arr[l-1];
        System.out.print("\nsum from "+l+" to "+r+" elements "+ans);
    }
}