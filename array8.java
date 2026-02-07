import java.util.Arrays;

class Arrayexample{
    void printarray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
public class array8 {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        System.out.println("original Array1: ");
        int[] arr1 = new int[4];
        arr1[0] = 2;
        arr1[1] = 7;
        arr1[2] = 8;
        arr1[3] = 3;
        obj.printarray(arr1);
        System.out.println("\nCopyed Array2: ");
        int[] arr2 = Arrays.copyOf(arr1,arr1.length);
        obj.printarray(arr2);
    }
}
