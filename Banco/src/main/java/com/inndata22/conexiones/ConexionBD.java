package main.java.com.inndata22.conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
 
    private static final String URL = "jdbc:mysql://localhost:3306/innbank";
    private static final String USER = "root";
    private static String PASSWORD = "1234";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

}
