import java.util.Scanner;
class Arrayexample{
    void sorted(){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];
        boolean check = false;
        System.out.println("Enter the element of the Array[5]: ");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int j=1;j<arr.length;j++){
            if(arr[j-1]<arr[j]){
                check = true;
                break;
            }
        }
        System.out.print("\nArray Sorted: "+check); 
    }
}

public class array11 {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.sorted();
    }
    
}
