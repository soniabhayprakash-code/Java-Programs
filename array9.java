import java.util.Scanner;
class Arrayexample{
    void searching(){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[8];
        System.out.println("Enter the elements of the Array:");
        for(int i=0;i<8;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Array: ");
        for(int i=0;i<8;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.print("\nEnter a number: ");
        int x = sc.nextInt();
        int count = 0;
        for(int i=0;i<8;i++){
            if(arr[i]==x){
                count++;
            }
        }
        System.out.print("\nThis number is "+count+" times present in this Array.");

    }
}

public class array9 {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.searching();
    }
}
