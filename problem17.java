import java.util.Scanner;
public class problem17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the Array(row/colum): ");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] arr = new int[r][c];
        System.out.println("\nEnter elements of the Array:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int toprow = 0;
        int bottomrow = r-1;
        int leftcolum = 0;
        int rightcolum = c-1;
        int totalelement = 0;
        System.out.println("\nSpiral order of this Array is:");
        while(totalelement<r*c){
            for(int j=leftcolum;j<=rightcolum && totalelement<r*c;j++){
                System.out.print(arr[toprow][j]+" ");
                totalelement++;
            }
            toprow++;
            for(int i=toprow;i<=bottomrow && totalelement<r*c;i++){
                System.out.print(arr[i][rightcolum]+" ");
                totalelement++;
            }
            rightcolum--;
            for(int j=rightcolum;j>=leftcolum && totalelement<r*c;j--){
                System.out.print(arr[bottomrow][j]+" ");
                totalelement++;
            }
            bottomrow--;
            for(int i=bottomrow;i>=toprow && totalelement<r*c;i--){
                System.out.print(arr[i][leftcolum]+" ");
                totalelement++;
            }
            leftcolum++;
        }
    }
}
