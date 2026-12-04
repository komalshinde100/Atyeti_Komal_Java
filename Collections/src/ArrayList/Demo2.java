package ArrayList;

import java.util.ArrayList;
import java.util.List;

public class Demo2 {
    static void main() {
        List<String> list = new ArrayList<>();
//        list.add("apple", "mango", "grapes"); //list.add() adds only one element at a time.

        list.addAll(List.of("mango", "grapes"));
        System.out.println(list);

    }
}

//add() = one element; addAll() = multiple elements.
