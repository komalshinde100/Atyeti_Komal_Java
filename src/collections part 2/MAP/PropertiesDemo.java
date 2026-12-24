package MAP;

import java.util.*;
import java.io.*;

class PropertiesDemo {
    public static void main(String[] args) throws Exception {

        Properties p = new Properties();

        FileInputStream fis = new FileInputStream("MAP/ABC.properties");

        p.load(fis);

        System.out.println(p);

        String s = p.getProperty("Komal");

        System.out.println(s);

        p.setProperty("Bob", "8888");

        FileOutputStream fos = new FileOutputStream("MAP/ABC.properties");

        p.store(fos, "Updated by Durga");
    }
}