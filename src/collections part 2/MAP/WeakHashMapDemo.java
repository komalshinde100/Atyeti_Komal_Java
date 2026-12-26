package MAP;
import java.util.*;

class WeakHashMapDemo {
    public static void main(String[] args) throws Exception {

        WeakHashMap m = new WeakHashMap();
        Temp1 t = new Temp1();
        m.put(t, "Durga");
        System.out.println(m);
        t = null;
        System.gc();
        Thread.sleep(5000);
        System.out.println(m);
    }
}

class Temp1 {
    public String toString() {
        return "temp1";
    }

    @SuppressWarnings("removal")
    @Override
    protected void finalize() throws Throwable {
        System.out.println("finalize");
    }
}




//output is {temp = durga}