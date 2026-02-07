import java.util.Scanner;
class Arrayexample{
    void demoarray(){
        Scanner sc = new Scanner(System.in);
        int[][] array = new int[4][4];
        System.out.print("Enter the elements of the Array: ");
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
            array[i][j] = sc.nextInt();
            }
        }
        System.out.println("Array:");
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
            System.out.print(array[i][j]+" ");
            }
            System.out.println();
        }

    }
}

public class array6 {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.demoarray();
    }
}
