import java.util.*;
public class hashmap1 {
    public static void main(String[] args) {
        int[] arr = {1,2,5,1,4,4,6,1};
        Map<Integer,Integer> freq = new HashMap<>();
        for(int ele:arr){
            if(!freq.containsKey(ele)){
                freq.put(ele,1);
            }
            else{
                freq.put(ele,freq.get(ele)+1);
            }
        }
        System.out.println(freq);
        int maxvalue = 0;
        int anskey = -1;
        for(var ele:freq.entrySet()){
            if(maxvalue<ele.getValue()){
                maxvalue = ele.getValue();
                anskey = ele.getKey();
            }
        }
        System.out.println(anskey);
    }
    
}
