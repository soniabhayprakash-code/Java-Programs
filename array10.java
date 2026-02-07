import java.util.Scanner;
class Arrayexample{
    void lastoccurrence(){
        Scanner sc = new Scanner(System.in);
        int[] arr = {5,5,6,7,8,5};
        System.out.println("Array:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.print("\nEnter a number: ");
        int x = sc.nextInt();
        int lastindex = -1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                lastindex = i;
            }
        }
        System.out.print("The last occurrence of "+x+" is "+lastindex);
    }
}

public class array10 {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.lastoccurrence();
    }
}
