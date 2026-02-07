public class squareroot {

    static int squareroot(int num){
        int str = 0,end = num;
        int ans = -1;
        while(str<=end){
            int mid = str + (end-str)/2;
            int val = mid*mid;
            if(val==num){
                return mid;
            }
            else if(val<num){
                ans = mid;
                str = mid+1;
            }
            else{
                end = mid-1; 
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int num = 9;
        System.out.print(squareroot(num));
    }
    
}
