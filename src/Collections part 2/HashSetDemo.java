package Set;

import java.util.HashSet;

public class HashSetDemo {
    static void main() {
        HashSet h= new HashSet();
        h.add("k");
        h.add("o");
        h.add("m");
        h.add("a");
        h.add(null);
        h.add(99);
        System.out.println(h.add("k "));
        System.out.println(h);
    }
}
