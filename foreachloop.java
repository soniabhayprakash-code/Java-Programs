class Arrayexample{
    void demoarray(){
        int[] arr = new int[4];
        arr[0] = 34;
        arr[1] = 14;
        arr[2] = 24;
        arr[3] = 84;
        for(int array : arr){
            System.out.print(array+" ");
        }

    }
}
public class foreachloop {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.demoarray();
    }
    
}
