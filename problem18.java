import java.util.Scanner;
public class problem18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entera number: ");
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        int toprow = 0;
        int bottomrow = n-1;
        int leftcolum = 0;
        int rightcolum = n-1;
        int count = 1;
        System.out.println("\nSpiral order of Array is:");
        while(count<=n*n){
            for(int j=leftcolum;j<=rightcolum && count<=n*n;j++){
                arr[toprow][j] = count++;
            }
            toprow++;
            for(int i=toprow;i<=bottomrow && count<=n*n;i++){
                arr[i][rightcolum] = count++;
            }
            rightcolum--;
            for(int j=rightcolum;j>=leftcolum && count<=n*n;j--){
                arr[bottomrow][j] = count++;
            }
            bottomrow--;
            for(int i=bottomrow;i>=toprow && count<=n*n;i--){
                arr[i][leftcolum] = count++;
            }
            leftcolum++;
        }
        System.out.println();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
