import java.util.Scanner;
public class problem10 {

    static int sum(int[] arr){
        int sum = 0;
        int n = arr.length;
        for(int i=0;i<n;i++){
            sum = sum + arr[i];
        }
        return sum;
    }

    static boolean check(int[] arr){
        int sum = sum(arr);
        int prifsum = 0;
        int n = arr.length;
        for(int i=0;i<n;i++){
            prifsum += arr[i];
            int suffsum = sum - prifsum;
            if(prifsum==suffsum){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the Array: ");        
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("\nEnter "+n+" elements:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        } 
        System.out.print(check(arr));
    }     
}