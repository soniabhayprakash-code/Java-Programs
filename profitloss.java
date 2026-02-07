import java.util.Scanner;
public class profitloss {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter cost price:");
    int n = sc.nextInt();
    System.out.print("Enter selling price:");
    int m = sc.nextInt();
    if(n>m){
        System.out.println("You gain loss and the loss amount is "+(n-m)+".");
    }
    else if(n==m){
        System.out.println("No profit no loss.");
    }
    else{
        System.out.println("You gain profit and the profit amount is "+(m-n)+".");
    }
  }
}
