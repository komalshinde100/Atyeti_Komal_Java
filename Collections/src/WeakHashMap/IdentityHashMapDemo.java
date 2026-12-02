package WeakHashMap;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class IdentityHashMapDemo {
    static void main() {
//        String s1= new String("key");
//        String s2 = new String("key");
//        System.out.println(System.identityHashCode(s1));
//        System.out.println(System.identityHashCode(s2));
//
//        Map<String, Integer> map = new IdentityHashMap<>();
//       map.put(s1,1);
//       map.put(s2,2);
//        System.out.println(map);




//        IdentityHashMap<String, Integer> map = new IdentityHashMap<>();
//
//        String s1 = new String("Java");
//        String s2 = new String("Java");
//
//        map.put(s1, 10);
//        map.put(s2, 20);
//
//        System.out.println(map.size());




        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(3, "Java");
        map.put(1, "Python");
        map.put(2, "Spring");
        map.put(1, "SQL");

        System.out.println(map);
    }
}
