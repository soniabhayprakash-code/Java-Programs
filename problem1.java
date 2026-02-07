public class problem1 {

    static void swapvalue(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }  

    static void reversearray(int[] arr){
        int i=0, j=arr.length-1;
        while(i<j){
            swapvalue(arr,i,j);
            i++;
            j--;
        }

    }
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6};
        reversearray(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    
}
