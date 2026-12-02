package HashMap;

import java.nio.charset.IllegalCharsetNameException;
import java.sql.SQLOutput;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {
    static void main() {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>(11, 0.5f, true);
        linkedHashMap.put("orange", 101);
        linkedHashMap.put("guava", 102);
        linkedHashMap.put("apple", 103);

        linkedHashMap.get("apple");
        linkedHashMap.get("orange");

        System.out.println(linkedHashMap);



    }
}
