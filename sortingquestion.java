public class sortingquestion {

    static void sorting(int[] arr){
        int n = arr.length;
        int x=-1,y=-1;
        for(int i=1;i<n;i++){
            if(arr[i-1]>arr[i]){
                if(x == -1){
                    x = i-1;
                    y = i;
                }
                else{
                    y = i;
                }
            }
        }
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,5,3,4,7,9,6};
        sorting(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
