public class printpermutations {

    public static void permutations(String s, String t){
        if(s.equals("")){
            System.out.println(t);
            return;
        } 
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i); // A or B or C
            String left = s.substring(0, i); // A or AB
            String right = s.substring(i+1); // BC or C
            String total = left +  right;
            permutations(total, t+ch);
        }
    }
    public static void main(String[] args) {
        String s = "ABC";
        permutations(s, "");
    }
    
}
