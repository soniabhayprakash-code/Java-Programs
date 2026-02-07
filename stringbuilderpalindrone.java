import java.util.*;
public class stringbuilderpalindrone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder gtr = new StringBuilder(str);
        gtr.reverse();
        String s = gtr + "";
        if(str.equals(s)) System.out.print("Palindrome");
        else System.out.print("Not Palindrome");
    }
}
