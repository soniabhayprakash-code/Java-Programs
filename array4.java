import java.text.BreakIterator;

class Arrayexample{
    void searching(){
        int[][] arr = {{10,20,31},{22,15,63},{25,84,29}};
        int num = 22;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i][j]==num){
                    System.out.println("Number is present and the index of this number is ["+i+"] "+"["+j+"]");
                    break;
                  }
                }
            }
        }
    }
public class array4 {
    public static void main(String[] args) {
        Arrayexample obj = new Arrayexample();
        obj.searching();
    }
    
}
