import java.util.Scanner;
public class problem7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the Array: ");        
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("\nEnter "+n+" elements:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int[] prisum = new int[n];
        prisum[0] = arr[0];
        for(int i=1;i<n;i++){
            prisum[i] = prisum[i-1] + arr[i];
        }
        System.out.println("\nPrefix sum of this Array is:");
        for(int i=0;i<n;i++){
            System.out.print(prisum[i]+" ");
        }
    }
    
}
