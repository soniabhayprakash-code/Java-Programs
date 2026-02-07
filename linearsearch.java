import java.util.Scanner;
public class linearsearch {

    static boolean search(int[] arr,int tar,int idx){
        if(idx >= arr.length){
            return false;
        }
        if(arr[idx]==tar){
            return true;
        }
        return search(arr, tar, idx+1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {2,5,7,8,9,1};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.print("\nEnter target: ");
        int tar = sc.nextInt();
        System.out.println("\nResult: "+search(arr, tar, 0));
    }
}
