class arrayexample{
    void demoarray(){
        int[][] arr = {{1,2,3,4},{1,2,3,4},{2,1,4,3},{2,1,4,3}};
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.print("The length of the array is: "+arr.length);
    }
}
public class array1 {
    public static void main(String[] args) {
        arrayexample obj = new arrayexample();
        obj.demoarray();
    }
    
}
