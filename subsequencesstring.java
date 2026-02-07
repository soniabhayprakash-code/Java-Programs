import java.util.ArrayList;
import java.util.Scanner;
public class subsequencesstring {

    static ArrayList<String> getparts(String s){
        ArrayList<String> ans = new ArrayList<>();
        if(s.length() == 0){
            ans.add("");
            return ans;
        }
        char ch = s.charAt(0);
        ArrayList<String> smallans = getparts(s.substring(1));
        for(String ss : smallans){
            ans.add(ss);
            ans.add(ch + ss);
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Write a String");
        String s = sc.nextLine();
        ArrayList<String> ans = getparts(s);
        for(String ss : ans){
            System.out.print(ss+" ");
        }
    }
}
