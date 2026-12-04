package LinkedList;

import java.util.HashMap;
import java.util.Set;

public class HashMapDemo {
    static void main() {
        HashMap<Integer, String> hashMap = new HashMap<>(17, 0.5f);
        hashMap.put(1, "Komal");
        hashMap.put(2, "Aarya");;
        hashMap.put(3, "Prerana");

        System.out.println(hashMap);

        String student = hashMap.get(3);
        System.out.println(student);

        System.out.println(hashMap.containsKey(4));
        System.out.println(hashMap.containsValue("Komal"));


        Set<Integer> keys = hashMap.keySet();
        for(int i:  keys){
            System.out.println(hashMap.get(i));
        }
    }
}
