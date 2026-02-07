import java.util.Scanner;
public class pascalTriangle{
    public static long fac(long m){
        if(m==0) return 1;
        return m * fac(m-1);
    }
    public static long combination(int i,int j){
        long icj = fac(i)/(fac(j)*fac(i-j));
        return icj;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int k=0;k<n-i;k++){
                System.out.print(" "+" ");
            }
            for(int j=0;j<=i;j++){
                System.out.print(combination(i,j)+"   ");
            }
            System.out.println();
        }
    }
}