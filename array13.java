import java.util.Scanner;
class ArrayExample{
    void triplesum(){
        Scanner sc = new Scanner(System.in); 
        int[] arr = {2,3,4,5,6,7};
        System.out.println("Array:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.print("\nEnter a number: ");
        int x = sc.nextInt();
        System.out.println("\nHere some combinations whose sum is "+x);
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                for(int k=i+2;k<arr.length;k++){
                    if(arr[i]+arr[j]+arr[k]==x){
                    System.out.print("("+arr[i]+","+arr[j]+","+arr[k]+")\t");
                    }
                }
            }
        }
    }
}

public class array13 {
    public static void main(String[] args) {
        ArrayExample obj = new ArrayExample();
        obj.triplesum();
    }
    
}
