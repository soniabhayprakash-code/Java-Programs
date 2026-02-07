public class array17 {
    public static void main(String[] args) {
        int[] arr = {90,45,32,68,77,12};
        System.out.println("Array:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        int min = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(min>arr[i]){
                min = arr[i];
            }
        }
        System.out.print("\nMinimum value is "+min);
        for(int i=0;i<arr.length;i++){
            if(min==arr[i]){
                arr[i] = Integer.MAX_VALUE;
            }
        }
        int m = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(m>arr[i]){
                m = arr[i];
            }
        }
        System.out.print("\nSecond minimum value is "+m);
    }
    
}
