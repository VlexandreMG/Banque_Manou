package dao.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class BaseAccess {

    private static final String URL = "jdbc:mysql://localhost:3306/Banque";
    private static final String USER = "root";
    private static final String PASSWD = "root";
    private static final String CLASSNAME = "com.mysql.cj.jdbc.Driver";

    private BaseAccess(){
        
    }

    public static Connection connect() {
        try {
            Class.forName(CLASSNAME);
            return DriverManager.getConnection(URL, USER, PASSWD);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
