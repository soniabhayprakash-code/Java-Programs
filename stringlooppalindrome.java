import java.util.*;
public class stringlooppalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Write a String: ");
        String str = sc.nextLine();
        int i=0,j=str.length()-1;
        boolean flag = true;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                flag = false;;
                break;
            }
            i++;
            j--;
        }
        if(flag==true) System.out.print("Palindrome");
        else System.out.print("Not Palindrome");
    }
    
}
