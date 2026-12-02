import java.util.concurrent.ConcurrentSkipListMap;

public class ConcurrentSkipListMapDemo {
    static void main() {
        ConcurrentSkipListMap<String,Integer> map = new ConcurrentSkipListMap<>();
        map.put("Apple", 2);
        System.out.println(map);
    }
}
