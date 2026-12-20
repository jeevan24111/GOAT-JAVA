// package DAY25.06-Maps;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class mapsinjava {
    public static void main(String[] args) {
        HashMap<Integer,Integer>s1=new HashMap<>();
        s1.put(12, 100);
        s1.put(13, 101);
        s1.put(12, 100);
        System.out.println(s1);
        System.out.println(s1.get(12));
        System.out.println(s1.isEmpty());
        System.out.println(s1.containsKey(13));
        System.out.println(s1.containsValue(100));
        System.out.println(s1.remove(13));
        System.out.println(s1); 
    }
    
}
