public class bestjump {

    static int best(int[] h,int idx){
        if(idx == h.length-1){
            return 0;
        }
        int opt1 = Math.abs(h[idx]-h[idx+1]) + best(h, idx+1);
        if(idx == h.length-2){
            return opt1;
        }
        int opt2 = Math.abs(h[idx]-h[idx+2]) + best(h, idx+2);
        return Math.min(opt1, opt2);
    }
    public static void main(String[] args) {
        int[] h = {20,40,60,90,70,50};
        System.out.print(best(h, 0));
    }
}
