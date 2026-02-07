public class sumofelements {

    static int sumofarrayelement(int[] arr,int idx){
        if(idx==arr.length-1){
            return arr[idx];
        }
        int smallans = sumofarrayelement(arr, idx+1);
        return smallans + arr[idx];
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        System.out.print("Sum of elements is: "+sumofarrayelement(arr, 0));
    }
}
