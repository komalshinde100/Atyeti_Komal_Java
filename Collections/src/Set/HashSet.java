package Set;

import java.util.ArrayList;
import java.util.List;

public class HashSet {
    static void main() {
        List<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        for (Integer num : list) {
            if (num == 20) {
                list.remove(num);
            }
        }

        System.out.println(list);
    }
}