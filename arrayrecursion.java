public class arrayrecursion {

    static void printarr(int[] arr,int idx){
        if(idx==arr.length){
            return;
        }
        System.out.print(arr[idx]+" ");
        printarr(arr, idx+1);
    }
    public static void main(String[] args) {
        int[] arr = {1,2,4,3,5,6,8,4};
        printarr(arr, 0);
    }
}
