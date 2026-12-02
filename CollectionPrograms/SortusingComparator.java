package CollectionPrograms;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SortusingComparator {
    static void main() {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(30);
        list.add(10);
        list.add(50);
        list.add(20);

        list.sort(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1-o2;
            }
        });
        System.out.println(list);
    }
}
