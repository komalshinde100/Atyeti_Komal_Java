package Arrays;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicateRemove {
    public static void main() {
        int[] a = {5,4,4,3,5,1,2};

//        HashMap<Integer,Integer> hashMap = new HashMap<>();
//        for(int x: a){
//            hashMap.put(x,hashMap.getOrDefault(x,0)+1);
//        }
        HashSet<Integer> hashSet = new HashSet<>();
        for(int x:a ){
            hashSet.add(x);


        }
        System.out.println(hashSet);
    }
}
