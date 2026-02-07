class Arrayexample{
    void demoarray(){
        int[] array = {11,12,13,14,15,16,17};
        for(int i=0;i<7;i++){
            System.out.print(array[i]+" ");
        }
        // System.out.print(array[0]+" ");
        // System.out.print(array[1]+" ");
        // System.out.print(array[2]+" ");
        // System.out.print(array[3]+" ");
        // System.out.print(array[4]+" ");
        // System.out.print(array[5]+" ");
        // System.out.print(array[6]);
    }
}
public class array{
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.demoarray();
    }
}