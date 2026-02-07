class Arrayexample{
    void maximum(){
        int[][] arr = {{10,22,31},{40,15,63},{25,84,29}};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        int max = 0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(max<arr[i][j]){
                    max = arr[i][j];
                }
            }
        }
        System.out.print("The maximum element in this array is: "+max);
    }
}
public class array3 {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.maximum();
    }
    
}
