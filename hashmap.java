import java.util.*;
public class hashmap {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Abhay", 10);
        map.put("Aman", 20);
        map.put("Abhinav", 13);
        map.put("Aditya", 24);
        map.put("Asutosh", 15);
        map.put("Ankit", 36);
        System.out.println(map);
        // System.out.println(map.keySet());
        // System.out.println(map.values());
        for(String key: map.keySet()){
            System.out.printf("Age of %s is %d\n",key,map.get(key));
        }
    }
    
}
