class Arrayexample{
    void max(){
        int[] arr = {76,90,11,88,45,89};
        System.out.println("Array:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max = arr[i];
            }
        }
        System.out.print("\nMaximum value is: "+max);
        for(int i=0;i<arr.length;i++){
            if(arr[i]==max){
                arr[i] = Integer.MIN_VALUE;
            }
        }
        int[] arr1 = new int[6];
        for(int i=0;i<arr1.length;i++){
            arr1[i] = arr[i];
        }
        int m = (Integer.MIN_VALUE);
        for(int i=0;i<arr1.length;i++){
            if(m<arr1[i]){
                m = arr1[i];
            }
        }
        System.out.print("\nSecond maximum value is: "+m);
    }
}

public class array15 {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.max();
    }
    
}
