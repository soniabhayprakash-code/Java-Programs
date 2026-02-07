public class sortingalgorithm {

    static void sorting(int[] arr){
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            int minidx = i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[minidx]){
                    minidx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minidx];
            arr[minidx] = temp;
        }
    }
    public static void main(String[] args) {
        int[] arr = {3,6,2,1,9,8};
        sorting(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    
}
