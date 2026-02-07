import java.util.Scanner;
public class pattern9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        for(int i=1;i<n+1;i++){
            for(int j=0;j<i;j++){
                if(j==0 || j==i-1){
                    System.out.print("*");
                }
                else{
                    if(i!=n){
                        System.out.print(" ");
                    }
                    else{
                        System.out.print("*");
                    }
                }
            }
            System.out.println();
        }
    }
}