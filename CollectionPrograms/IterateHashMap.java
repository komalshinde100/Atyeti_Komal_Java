package CollectionPrograms;

import javax.print.DocFlavor;
import java.util.HashMap;
import java.util.Map;

public class IterateHashMap {
    static void main() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("java", 89);
        map.put("sql", 90);
        map.put("mongodb", 76);

        for (Map.Entry<String, Integer> entry: map.entrySet()){
            System.out.println(entry.getKey()+ "=" + entry.getValue());


//            System.out.println(entry.getKey());
//            System.out.println(entry.getValue());
        }
    }
}
