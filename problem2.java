import java.util.Scanner;

public class problem2 {

    static void rotating(int[] arr){
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter the Rotation of the Array: ");
        int k = sc.nextInt();
        int n = arr.length;
        k = k % n;
        int[] ans = new int[n];
        int j=0;
        for(int i=n-k;i<n;i++){
            ans[j++] = arr[i];
        }
        for(int i=0;i<n-k;i++){
            ans[j++] = arr[i];
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(ans[i]+" ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        System.out.println("Array:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        rotating(arr);
    }
    
}
