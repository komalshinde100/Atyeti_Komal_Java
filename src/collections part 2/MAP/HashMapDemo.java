package MAP;

import java.util.*;

class HashMapDemo {
    public static void main(String[] args) {

        HashMap m = new HashMap();

        m.put("Bob", 700);
        m.put("Alice", 800);
        m.put("Sam", 200);
        m.put("Toto", 500);

        System.out.println(m);

        System.out.println(m.put("Bob", 1000));

        Set s = m.keySet();
        System.out.println(s);

        Collection c = m.values();
        System.out.println(c);

        Set s1 = m.entrySet();
        System.out.println(s1);

        Iterator itr = s1.iterator();

        while (itr.hasNext()) {
            Map.Entry m1 = (Map.Entry) itr.next();

            System.out.println(m1.getKey() + " " + m1.getValue());

            if (m1.getKey().equals("Toto")) {
                m1.setValue(1000);
            }
        }

        System.out.println(m);
    }
}