import java.util.*;
public class togglechar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Write a String: ");
        StringBuilder str = new StringBuilder(sc.nextLine());
        for(int i=0;i<str.length();i++){
            boolean flag = true;
            char ch = str.charAt(i);
            if(ch == ' ') continue;
            int ascii = (int)ch;
            if(ascii>=97) flag = false;
            if(flag==true){
                ascii = ascii + 32;
                char ch1 = (char)ascii;
                str.setCharAt(i, ch1);
            }
            else{
                ascii = ascii - 32;
                char ch1 = (char)ascii;
                str.setCharAt(i, ch1);
            }
        }
        System.out.print("Result: ");
        System.out.print(str);
    }
}
