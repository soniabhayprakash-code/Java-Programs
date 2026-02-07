public class problem6 {

    static void sort(int[] arr){
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        return;
    }
    public static void main(String[] args) {
        int[] arr = {-7,-10,-1,-12,-2,-8};
        System.out.println("Array:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        int right = 0;
        int left = arr.length-1;
        int[] ans = new int[6];
        int k = 0;
        while(right<=left){
            if(Math.abs(arr[right])<Math.abs(arr[left])){
                ans[k++] = arr[right]*arr[right];
                right++;
            }
            else{
                ans[k++] = arr[left]*arr[left];
                left--;
            }
        }
        System.out.println("\nSorted Array:");
        reverse(ans);
    }
    
}
