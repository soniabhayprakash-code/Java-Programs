import java.util.Scanner;
public class sequencestringpart {

    static void printpart(String s,String currans){
        if(s.length()==0){
            System.out.print(currans+" ");
            return;
        }
        char currchar = s.charAt(0);
        String substring = s.substring(1);
        printpart(substring,currans+currchar);
        printpart(substring, currans);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        printpart(s,"");
    }
}
