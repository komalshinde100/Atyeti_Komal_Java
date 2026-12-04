package WeakHashMap;

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMap01 {
    static void main() {

        NavigableMap<Integer, String> navigableMap = new TreeMap<>();
        navigableMap.put(1, "one");
        navigableMap.put(2, "two");
        navigableMap.put(5, "five");
        System.out.println(navigableMap.lowerKey(2));
        System.out.println(navigableMap.ceilingKey(5));
    }
}
