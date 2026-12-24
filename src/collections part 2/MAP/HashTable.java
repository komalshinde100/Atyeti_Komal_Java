package MAP;

import java.util.*;

class HashTableDemo {
    public static void main(String[] args) {

        Hashtable h = new Hashtable();

        h.put(new Temp(6), "A");
        h.put(new Temp(10), "B");
        h.put(new Temp(15), "C");
        h.put(new Temp(20), "D");
        h.put(new Temp(25), "E");
        h.put(new Temp(30), "F");

        System.out.println(h);
    }
}

class Temp {
    int i;

    Temp(int i) {
        this.i = i;
    }

    public int hashCode() {
        return i;
    }

    public String toString() {
        return i + "";
    }
}
