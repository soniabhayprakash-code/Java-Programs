class Arrayexample{
    void demoarray(){
        int[][] arr = {{1,0,1,0},{1,1,0,0},{1,0,0,1},{0,1,0,1}};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                sum += arr[i][j];
            }
        }
        System.out.print("The sum of the elements is: "+sum);

    }
}
public class array2 {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.demoarray(); 
        
    }
    
}
