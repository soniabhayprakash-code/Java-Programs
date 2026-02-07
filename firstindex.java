public class firstindex {

    static int binarysearch(int[] arr,int target){
        int n = arr.length;
        int str = 0,end = n-1;
        int found = -1;
        while(str<=end){
            int mid = str + (end-str)/2; 
            if(target==arr[mid]){
                found = mid;
                end = mid-1;  // for the last index change str = mid+1;
            }
            else if(target<arr[mid]){
                end = mid-1;
            }
            else{
                str = mid+1;
            }
        }
        return found;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,3,3,4,4,4,4,5,5,5,5,5};
        int target = 3;
        System.out.print(binarysearch(arr, target));
    }
}
