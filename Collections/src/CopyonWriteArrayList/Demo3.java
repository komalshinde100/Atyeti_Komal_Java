package CopyonWriteArrayList;

import java.util.concurrent.CopyOnWriteArrayList;

public class Demo3 {
//    import java.util.concurrent.CopyOnWriteArrayList;


        public static void main(String[] args) {
            CopyOnWriteArrayList<Integer> list =
                    new CopyOnWriteArrayList<>();

            list.add(10);
            list.add(20);
            list.add(30);

            var iterator = list.iterator();

            list.add(40);

            while (iterator.hasNext()) {
                System.out.println(iterator.next());
            }

            System.out.println(list);
        }

}
