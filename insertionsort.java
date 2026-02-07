public class insertionsort{

    static void insertion(int[] arr){
        int n = arr.length;
        for(int i=1;i<n;i++){
            int j = i;
            while(j>0 && arr[j]<arr[j-1]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {90,70,50,80,99,33,20};
        insertion(arr);
        for(int val:arr){
            System.out.print(val+" ");
        }
    }
}