import java.util.Scanner;
class Arrayexample{
    void demoarray(){
        Scanner sc = new Scanner(System.in);
        int[] array = new int[5];
        System.out.print("Enter the elements of the Array: ");
        for(int i=0;i<5;i++){
            array[i] = sc.nextInt();
        }
        System.out.println("Array:");
        for(int i=0;i<5;i++){
            System.out.print(array[i]+" ");
        }

    }
}

public class array5 {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.demoarray();
    }
}
