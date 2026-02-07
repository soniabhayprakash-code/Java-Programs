import java.util.Scanner;
public class problem11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the first Array(row/colum): ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int[][] arr = new int[r1][c1];
        System.out.println("\nEnter first Array elements:");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.print("\nEnter size of the second Array(row/colum): ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        int[][] brr = new int[r2][c2];
        System.out.println("\nEnter second Array elements:");
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                brr[i][j] = sc.nextInt();
            }
        }
        int[][] crr = new int[r1][c2];
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                crr[i][j] = 0;
            }
        }
        if(c1!=r2){
            System.out.print("\nMultiplication not possible.");
        }
        else{
            for(int i=0;i<r1;i++){
                for(int j=0;j<c2;j++){
                    for(int k=0;k<c1;k++){
                        crr[i][j] += arr[i][k]*brr[k][j]; 
                    }
                }
            }
            System.out.println("\nMultiplication of Arrays is: ");
            for(int i=0;i<r1;i++){
                for(int j=0;j<c2;j++){
                    System.out.print(crr[i][j]+" ");
                }
                System.out.println();
            }
        }
    }
}
