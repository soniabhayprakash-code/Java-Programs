class Arrayexample{
    void changearray(int[] arr){
        for(int i=0;i<arr.length;i++){
            arr[i] = 0;
        }
    }
}

public class array7 {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        int[] arr = new int[3];
        arr[0] = 6;
        arr[1] = 9;
        arr[2] = 8;

        obj.changearray(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
