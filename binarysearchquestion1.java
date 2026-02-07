public class binarysearchquestion1 {

    public static int binary(int[] arr){
        int low = 0;
        int high = arr.length-1;
        int missing = arr.length;
        while(low<=high){
            int mid = high + (low-high)/2;
            if(arr[mid]==mid){
                low = mid+1;
            }
            else{
                missing = mid;
                high = mid-1;
            }
        }
        return missing;
    }
    public static void main(String[] args) {
        int[] arr = {0,1,2,3,4,5,8};
        System.out.println(binary(arr));
    }
    
}
