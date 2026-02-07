public class sumofsubsets {

    static void subsetsum(int[] arr,int idx,int sum){
        if(idx >= arr.length){
            System.out.print(sum+" ");
            return;
        }
        subsetsum(arr, idx+1,sum);
        subsetsum(arr, idx+1, sum + arr[idx]);
    }
    public static void main(String[] args) {
        int[] arr = {2,4,5};
        subsetsum(arr, 0, 0);
    }
}
