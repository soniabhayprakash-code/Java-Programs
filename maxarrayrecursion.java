public class maxarrayrecursion {

    static int maxarray(int[] arr,int idx){
        if(idx==arr.length-1){
            return arr[idx];
        }
        int smallans = maxarray(arr, idx+1);
        return Math.max(smallans, arr[idx]);
    }
    public static void main(String[] args) {
        int[] arr = {3,5,9,4,6,2};
        System.out.print("Maximum element is: "+maxarray(arr, 0));
    }
}
