import java.util.Scanner;
class addition{
    int add(int a,int b){
        int ans = a + b;
        return ans;
    }
}
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        addition obj = new addition();
        System.out.println("Enter two numbers:");
        int n = sc.nextInt();
        int m = sc.nextInt();
        int ans = obj.add(n,m);
        System.out.println("Sum of input numbers:"+ans);
        
    }
    
}
