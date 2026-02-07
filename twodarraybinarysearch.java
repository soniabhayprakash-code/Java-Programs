public class twodarraybinarysearch {

    static boolean binarysearch(int[][] arr,int target){
        int n = arr.length,m = arr[0].length;
        int str = 0,end = n*m-1;
        while(str<=end){
            int mid = str+(end-str)/2;
            int midelement = arr[mid/m][mid%m];
            if(target == midelement) return true;
            if(target < midelement){
                end = mid-1;
            }
            else{
                str = mid+1;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},{4,5,6},{6,7,8}};
        int target = 6;
        System.out.print(binarysearch(arr, target));
    }
}
