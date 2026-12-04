package CollectionPrograms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ConvertListToSet {
    static void main() {

        List<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(120);
        list.add(50);
        list.add(60);
        list.add(70);
        list.add(10);

        Set<Integer> set = new HashSet<>(list);
        System.out.println(set);
        System.out.println(list);
    }
}



//If an interviewer asks, "Why do we convert a List into a Set?"
//
//You can answer:
//
//        "We convert a List into a Set mainly to remove duplicate elements because Set stores only unique elements."
//
//One important point: The original List is not modified. Only a new Set is created.