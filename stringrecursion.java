import java.util.Scanner;
public class stringrecursion {

    static String remove(String s,int idx){
        if(idx >= s.length()){
            return "";
        }
        String smallans = remove(s, idx+1);
        char ch = s.charAt(idx);
        if(ch == 'a'){
            return smallans;
        } 
        else{
            return ch + smallans;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.print(remove(s, 0));
    }
}
