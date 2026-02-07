import java.util.Scanner;
class ArrayExample{
    void findsum(){
        Scanner sc = new Scanner(System.in);
        int[] arr = {4,3,5,2,7,8};
        System.out.println("Array: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.print("\nEnter a number: ");
        int x = sc.nextInt();
        System.out.println("\nPairs of the elements whose sum is "+x);
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==x){
                    System.out.print("("+arr[i]+","+arr[j]+")\t");
                }
            }
        }
    }
}
public class array12 {
    public static void main(String[] args) {
        ArrayExample obj = new ArrayExample();
        obj.findsum();
    }
}