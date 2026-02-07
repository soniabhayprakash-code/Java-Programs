import java.util.*;
public class binarysearchquestion{

    public static int binary(int[] arr,int target){
        int low = 0;
        int high = arr.length;
        while(low<=high){
            int mid = high+(low-high)/2;
            if(arr[mid]>target) high = mid-1;
            else if(arr[mid]<target) low = mid+1;
            else{
                // if(arr[mid-1]==target) high = mid-1; // for lower bound index
                // else return mid;
                if(arr[mid+1]==target) low = mid+1;  // for upper bound index
                else return mid;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,1,2,3,4,5,5,5,6,7,8,8,8,9,10};
        System.out.print("Enter Target: ");
        int n = sc.nextInt();
        int X = binary(arr,n);
        System.out.println(X);
    }
}