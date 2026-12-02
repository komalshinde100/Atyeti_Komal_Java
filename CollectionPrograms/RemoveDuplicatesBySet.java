package CollectionPrograms;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesBySet {
    static void main() {
        int[] a = {12,12,43,65,45,43,10,98,10};
        Set<Integer> set = new HashSet<>();

        for(int num : a){
            if(!set.add(num)){
                System.out.println(num);
            }
        }
    }
}
