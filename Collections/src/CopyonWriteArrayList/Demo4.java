package CopyonWriteArrayList;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Iterator;

public class Demo4 {
    public static void main(String[] args) {
        CopyOnWriteArrayList<Integer> list =
                new CopyOnWriteArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        Iterator<Integer> it = list.iterator();

        it.next();
        it.remove();

        System.out.println(list);
    }
}
