package CopyonWriteArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

public class Demo2 {

        public static void main(String[] args) {
            CopyOnWriteArrayList<Integer> list =
                    new CopyOnWriteArrayList<>();

            list.add(10);
            list.add(20);
            list.add(30);

            for (Integer x : list) {
                if (x == 20) {
                    list.add(40);
                }
                System.out.println(x);
            }

            System.out.println(list);
        }
    }

