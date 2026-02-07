import java.util.*;
public class postfixToresultvalue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String postfix = sc.nextLine();
        Stack<Integer> val = new Stack<>();
        for(int i=0;i<postfix.length();i++){
            char ch = postfix.charAt(i);
            int ascii = (int)ch;
            if(ch>=48 && ch<=57){
                val.push(ascii-48);
            } else{
                int v2 = val.pop();
                int v1 = val.pop();
                if(ch=='+') val.push(v1+v2);
                if(ch=='-') val.push(v1-v2);
                if(ch=='*') val.push(v1*v2);
                if(ch=='/') val.push(v1/v2);
            }
        }
        System.out.println(val.peek());
    }
    
}
