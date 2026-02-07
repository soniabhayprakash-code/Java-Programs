public class recursivebinarysearch {

    static boolean binarysearch(int[] arr,int str,int end,int target){
        if(str>end) return false;
        int mid = str+(end-str)/2;
        if(target==arr[mid]){
            return true;
        }
        else if(target<arr[mid]){
            return binarysearch(arr, str, mid-1, target);
        }
        else{
            return binarysearch(arr, mid+1, end, target);
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        int target = 0;
        while(target<=10){
            System.out.printf("%d exist in Array: %b\n",target,binarysearch(arr, 0,arr.length-1,target));
            target++;
        }
    }
}
