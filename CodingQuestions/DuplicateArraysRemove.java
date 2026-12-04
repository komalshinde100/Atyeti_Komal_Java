package CodingQuestions;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicateArraysRemove {
    static void main() {
        int [] a= {1,2,3,2,1,3,4,5,32,0};
        Set<Integer> set = new LinkedHashSet<>();
        for(int num:a){
            set.add(num);

        }
        System.out.println(set);
    }
}


//HashSet guarantees uniqueness, not order.
//LinkedHashSet maintains the insertion order, not ascending order.