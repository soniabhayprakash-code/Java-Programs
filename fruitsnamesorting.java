public class fruitsnamesorting {
    public static void main(String[] args) {
        String[] fruits = {"apple","banana","papaya","mango","orange","pineapple","guava"};
        int n = fruits.length;
        for(int i=0;i<n-1;i++){
            int minidx = i;
            for(int j=i+1;j<n;j++){
                if(fruits[j].compareTo(fruits[minidx])<0){
                    minidx = j;
                }
            }
            String temp = fruits[i];
            fruits[i] = fruits[minidx];
            fruits[minidx] = temp;
        }
        for(String val:fruits){
            System.out.print(val+" ");
        }
    }
    
}
