class Arrayexample{
    void unique(){
        int[] arr = {1,2,3,4,3,2,1};
        System.out.println("Array:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        for(int i=1;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    arr[i] = -1;
                    arr[j] = -1;
                }
            }
        }
        int ans = -1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                ans = arr[i];
              }
            }
            System.out.print("\nUnique number is "+ans);
        }
    }
public class array14 {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.unique();
    }
    
}
