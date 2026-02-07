public class keypadrecursion {

    static void combination(String s,String[] kp,String res){
        if(s.length() == 0){
            System.out.print(res+" ");
            return;
        }
        int currnum = s.charAt(0) - '0';
        String currchoice = kp[currnum]; 
        for(int i=0;i<=currchoice.length()-1;i++){
            combination(s.substring(1), kp, res+currchoice.charAt(i));
        }
    }
    public static void main(String[] args) {
        String s = "999";
        String[] kp = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        combination(s, kp, "");
    }
    
}
