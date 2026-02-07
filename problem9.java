import java.util.Scanner;
public class problem9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the Array: ");        
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("\nEnter "+n+" elements:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int[] suff = new int[n];
        suff[0] = arr[n-1];
        for(int i=1;i<n;i++){
            suff[i] = suff[i-1] + arr[n-1-i];
        }
        System.out.println("\nSuffix sum of this Array is:");
        for(int i=n-1;i>=0;i--){
            System.out.print(suff[i]+" ");
        }
    }
}