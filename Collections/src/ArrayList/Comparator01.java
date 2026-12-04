package ArrayList;

import java.util.ArrayList;
import java.util.List;

public class Comparator01 {
    static void main() {
        List<Student> list = new ArrayList<>();
        list.add(new Student("charlie", 3.5));
        list.add(new Student("bob", 3.6));
        list.add(new Student("autum", 3.9));
        list.add(new Student("summer", 4));
        list.sort(null);
        System.out.print(list);
    }
}
