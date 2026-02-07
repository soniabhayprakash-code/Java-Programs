public class binarysearch{

    static boolean binarysearch(int[] arr,int target){
        int n = arr.length;
        int str = 0,end = n-1;
        while(str<=end){
            int mid = (str+end)/2;
            if(target==arr[mid]){
                return true;
            }
            else if(target<arr[mid]){
                end = mid-1;
            }
            else{
                str = mid+1;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        int target = 0;
        while(target <= 10){
            System.out.printf("%d exist is array: %b\n",target,binarysearch(arr, target));
            target++;
        }
    }
}