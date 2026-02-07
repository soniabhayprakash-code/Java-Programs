import java.util.Scanner;
public class searchindex {

    static void search(int[] arr,int tar,int idx){
        if(idx >= arr.length){
            return;
        }
        if(arr[idx]==tar){
            System.out.print(idx+" ");
        }
        search(arr, tar, idx+1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,1,1,1,1,1,1,1,1,1};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.print("\nEnter target: ");
        int tar = sc.nextInt();
        System.out.print("\nResult index: ");
        search(arr, tar, 0);
    }
}
