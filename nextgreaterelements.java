public class nextgreaterelements {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        int n = arr.length;
        int[] res = new int[n];
        for(int i=0;i<n;i++){
            res[i] = -1;
            for(int j=i+1;j<n;j++){
                if(arr[i]<arr[j]){
                    res[i] = arr[j];
                    break;
                }
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for(int k=0;k<n;k++){
            System.out.print(res[k]+" ");
        }
    }
    
}
