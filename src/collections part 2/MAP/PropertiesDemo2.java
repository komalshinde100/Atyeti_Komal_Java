package MAP;

import java.util.*;
import java.io.*;
import java.sql.*;

class PropertiesDemo2 {
    public static void main(String[] args) throws Exception {

        Properties p = new Properties();

        FileInputStream fis = new FileInputStream("MAP/DB.properties");

        p.load(fis);

        String url = p.getProperty("URL");
        String user = p.getProperty("user");
        String pwd = p.getProperty("pwd");

        Connection con = DriverManager.getConnection(url, user, pwd);
    }
}