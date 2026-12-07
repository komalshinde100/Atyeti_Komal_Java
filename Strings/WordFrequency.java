package Strings;

import java.util.HashMap;

public class WordFrequency {
    static void main() {
        String str = " java python spring java python string ";
        String [] words = str.trim().split("\\s+");

        HashMap<String, Integer> map = new HashMap<>();
        for (String word : words){
            if(map.containsKey(word)){
                map.put(word, map.get(word)+1);

            }else{
                map.put(word, 1);
            }
        }
        System.out.println(map);
    }
}
