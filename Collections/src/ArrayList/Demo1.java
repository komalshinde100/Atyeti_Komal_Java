package ArrayList;

import java.util.ArrayList;

public class Demo1 {
    static void main() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(1);
        arrayList.add(1);
        arrayList.add(1);
        arrayList.add(1);
        arrayList.add(1);

        arrayList.remove(1);
        arrayList.add(2,50);

        System.out.println(arrayList);
        System.out.println(arrayList.get(3));
    }
}
